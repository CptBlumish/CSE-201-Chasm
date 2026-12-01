import java.awt.Point;
import java.util.*;

public class MonsterAI {
    private final GridView grid;
    private Point pos;

    private int movesPerTurn;
    private int sightRange;
    private double spotHider;

    private boolean chase = false;
    private Point knownLocation = null;
    private int stunTurn = 0;
    private final java.util.Map<Point, Integer> hideSpot = new java.util.HashMap<>();
    private final Random rng;

    public MonsterAI(GridView grid, int sx, int sy, int movesPerTurn,
                    int sightRange, double spotHider, long seed) {
        this.grid = grid;
        this.pos = new Point(sx, sy);
        this.movesPerTurn = movesPerTurn;
        this.sightRange = sightRange;
        this.spotHider = spotHider;

        this.rng = new Random(seed);
    }

    public Point getPosition() {
        return pos;
    }
    public boolean chaseThem() {
        return chase;
    }

    public void onPlayerActs(Point playerPos, boolean soundMade, boolean hide) {
        if (stunTurn > 0) {
            stunTurn--;
            return;
        }

        boolean hasFix = false;
        if (!hide) {
            if (soundMade || canSee(playerPos)) {
                hasFix = true;
            }
        }
        else if(rng.nextDouble() < hideFindChance(playerPos)) {
            hasFix = true;
        }

        if (hasFix) {
            chase = true;
            knownLocation = new Point(playerPos);
        }

        for (int i = 0; i < movesPerTurn; i++) {
            Point target;
            
            if (chase && knownLocation != null) {
                target = knownLocation;
            } else {
                // picks a random spot on the map.
                target = new Point(rng.nextInt(grid.getWidth()), rng.nextInt(grid.getHeight()));
            }

            Point next = stepToward(target);
            if (next == null) {
                break;  // box in
            }
            pos = next;

            // caught them! (fixed logic to only catch if NOT hiding)
            if (pos.equals(playerPos) && !hide) {
                chase = false;
                knownLocation = null;
                stunTurn = 2;
                return;
            }

            // Reaches the last known spot.
	    // If nobody is there, give up.
            if (chase && pos.equals(knownLocation) && !pos.equals(playerPos)) {
                chase = false;
                knownLocation = null;
            }
        }
    }

    public void recordHideSpot(Point spot) {
        hideSpot.merge(spot, 1, Integer::sum);
    }

    public void scareAway() {
        chase = false;
        knownLocation = null;
        stunTurn = 3;
    }
    public void baitTowards(Point p) {
        chase = true;
        knownLocation = new Point(p);
    }

    // helper variables
    private double hideFindChance(Point spot) {
        int use = hideSpot.getOrDefault(spot, 0);
        return Math.min(0.95, spotHider * (1 + 0.35 * use));
    }

    private boolean canSee(Point t) {
        int dist = Math.abs(t.x - pos.x) + Math.abs(t.y - pos.y);
        return dist <= sightRange && clearLine(pos, t);
    }

    private boolean clearLine(Point a, Point b) {
        int x = a.x, y = a.y;
        int dx = Integer.signum(b.x - a.x);
        int dy = Integer.signum(b.y - a.y);
        while (x != b.x || y != b.y) {
            if (!grid.isWalkable(x + dx, y + dy)) {
                return false;
            }
            x += dx;
            y += dy;
            if (x == b.x) {
                dx = 0;
            }
            if (y == b.y) {
                dy = 0;
            }
        }
        return true;
    }

    private Point stepToward(Point target) {
        if (pos.equals(target)) {
            return null;
        }

        ArrayDeque<Point> q = new ArrayDeque<>();
        java.util.Map<Point, Point> parent = new java.util.HashMap<>();
        q.add(pos);
        parent.put(pos, null);

        int[] dx = {1, -1, 0, 0};
        int[] dy = {0, 0, 1, -1};

        boolean found = false;

        while(!q.isEmpty()) {
            Point cur = q.poll();
            if (cur.equals(target)) {
                found = true;
                break;
            }
            for (int i = 0; i < 4; i++) {
                Point n = new Point(cur.x + dx[i], cur.y + dy[i]);
                
                // If you haven't visited it, and it's walkable, add to queue.
                if (!parent.containsKey(n) && grid.isWalkable(n.x, n.y)) {
                    parent.put(n, cur);
                    q.add(n);
                }
            }
        }

        if (!found) return null; // No path exists

        // Walk backwards from target to find the first step.
        Point step = target;
        while (parent.get(step) != null && !parent.get(step).equals(pos)) {
            step = parent.get(step);
        }
        return step;
    }
}