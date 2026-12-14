import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * Plain-Java checks, no test framework needed. Run from the repo root:
 *   javac -d build src/*.java test/*.java && java -cp build PuzzleTests
 */
public class PuzzleTests {
	static int failures = 0;

	public static void main(String[] args) throws Exception {
		solvabilityUsesGoalBoard();
		solutionPathIncludesStartBoard();
		hillClimbResultsReportFullSize();
		puzzleSolvesBoardAlreadyAtOddParityGoal();
		puzzleRejectsBoardWithDifferentParityFromGoal();
		puzzlePrintsStartAndMoves();

		if (failures > 0) {
			System.out.println(failures + " check(s) failed");
			System.exit(1);
		}
		System.out.println("all checks passed");
	}

	static void check(boolean ok, String name) {
		System.out.println((ok ? "ok   " : "FAIL ") + name);
		if (!ok) {
			failures++;
		}
	}

	/** Builds a Graph from two 9-number boards, the same way Puzzle.main does. */
	static Graph board(int[] start, int[] goal) {
		ArrayList<Node> nodes = new ArrayList<Node>();
		for (int i = 0; i < start.length; i++) {
			Node n = new Node();
			n.current = i;
			n.num = start[i];
			nodes.add(n);
		}
		for (int i = 0; i < goal.length; i++) {
			for (Node n : nodes) {
				if (n.num == goal[i]) {
					n.goal = i;
				}
			}
		}
		return new Graph(nodes);
	}

	static final int[] ORDERED = {1, 2, 3, 4, 5, 6, 7, 8, 0};
	static final int[] SWAPPED = {1, 2, 3, 4, 5, 6, 8, 7, 0};

	static void solvabilityUsesGoalBoard() {
		check(board(ORDERED, ORDERED).isSolvable(), "ordered board reaches ordered goal");
		check(board(SWAPPED, SWAPPED).isSolvable(), "board equal to an odd-parity goal is solvable");
		check(!board(ORDERED, SWAPPED).isSolvable(), "ordered board cannot reach odd-parity goal");
		check(!board(SWAPPED, ORDERED).isSolvable(), "odd-parity board cannot reach ordered goal");
		check(board(new int[] {8, 1, 3, 4, 0, 2, 7, 6, 5}, ORDERED).isSolvable(),
				"known solvable board reaches ordered goal");
	}

	static void solutionPathIncludesStartBoard() {
		Graph root = board(ORDERED, ORDERED);
		List<Graph> single = Puzzle.solutionPath(root);
		check(single.size() == 1 && single.get(0) == root, "path of a solved board is the start board");
		check(root.toString().contains("Start"), "start board is labelled Start");

		Graph child = new Graph(root.nodes);
		child.parent = root;
		child.nodeChanged = 8;
		List<Graph> two = Puzzle.solutionPath(child);
		check(two.size() == 2 && two.get(0) == root && two.get(1) == child, "path runs from start to goal");
		check(child.toString().contains("Moved tile: 8"), "later boards name the moved tile");
	}

	static void hillClimbResultsReportFullSize() {
		ArrayList<Vertice> vertices = new ArrayList<Vertice>();
		check(HillClimb.formatResults(vertices).equals("Size: 0\n"), "empty result prints Size: 0");
		vertices.add(new Vertice(1, 2));
		vertices.add(new Vertice(200, 1));
		vertices.add(new Vertice(300, 1));
		check(HillClimb.formatResults(vertices).equals("1, 200, 300\nSize: 3\n"), "three vertices print Size: 3");
	}

	static void puzzleSolvesBoardAlreadyAtOddParityGoal() throws Exception {
		String out = runPuzzle("1 2 3\n4 5 6\n8 7 0\n\n1 2 3\n4 5 6\n8 7 0\n");
		check(!out.contains("no solution") && out.contains("Start"), "solved odd-parity board prints its start board");
	}

	static void puzzleRejectsBoardWithDifferentParityFromGoal() throws Exception {
		String out = runPuzzle("1 2 3\n4 5 6\n7 8 0\n\n1 2 3\n4 5 6\n8 7 0\n");
		check(out.contains("no solution"), "unreachable goal reports no solution");
	}

	static void puzzlePrintsStartAndMoves() throws Exception {
		String out = runPuzzle("1 2 3\n4 5 6\n7 8 0\n\n1 2 3\n4 5 6\n7 0 8\n");
		check(out.contains("Move #: 0") && out.contains("Start") && out.contains("Move #: 1")
				&& out.contains("Moved tile: 8"), "one-move solution prints start and move");
	}

	static String runPuzzle(String input) throws Exception {
		File f = File.createTempFile("puzzle", ".txt");
		f.deleteOnExit();
		PrintWriter w = new PrintWriter(f);
		w.print(input);
		w.close();

		String cp = System.getProperty("java.class.path");
		Process p = new ProcessBuilder("java", "-Xmx256m", "-cp", cp, "Puzzle", f.getPath())
				.redirectErrorStream(true).start();
		if (!p.waitFor(30, TimeUnit.SECONDS)) {
			p.destroyForcibly();
			return "TIMEOUT";
		}
		StringBuilder sb = new StringBuilder();
		BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream()));
		String line;
		while ((line = r.readLine()) != null) {
			sb.append(line).append('\n');
		}
		return sb.toString();
	}
}
