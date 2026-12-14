import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class Graph implements Comparable<Graph> {
	Graph parent;
	Node base;
	int steps = 0;
	int f = 0;
	int h = 0;
	int nodeChanged;
	
	ArrayList<Node> nodes = new ArrayList<Node>();
	
	public Graph() {

	}
	public Graph(ArrayList<Node> n) {
		for (Node a : n) {
			nodes.add(new Node(a));
		}
	}
	
	public void setParent(Graph g) {
		parent = g;
	}
	
	public Graph getParent() {
		return parent;
	}
	
	public boolean isGoalState() {
		for (Node n : nodes) {
			if (n.current != n.goal) {
				return false;
			}
		}
		
		return true;
	}
	
	public Node findBase() {
		for (Node node : nodes) {
			if (node.num == 0) {
				base = node;
				return node;
			}
		}
		return null;
	}
	
	public void findF() {		
		f = steps + h;
	}
	
	/*public void findH() {
		
		for (Node n : nodes) {
			if (n.num != '0') {
			if (n.current != n.goal) {
				h++;
			}
			}
		}
		
		//add 1 because we would be adding a step
		/*if (parent != null) {
			h = x + parent.steps + 1;
		} else {
			h = x + steps;
		}
		//won't work right now because I need have it for the node passed
		//x += checkLinearConflict();
		//h += steps;
	}*/
	
	
	
	public void findH() {
		
		double start = System.nanoTime();
		for (Node n : nodes) {
			if (n.current == 0) {
				if (n.goal == 1) {
					h += 1;
				} else if (n.goal == 2) {
					h += 4;
				} else if (n.goal == 3) {
					h += 1;
				} else if (n.goal == 4) {
					h += 2;
				} else if (n.goal == 5) {
					h += 5;
				} else if (n.goal == 6) {
					h += 4;
				} else if (n.goal == 7) {
					h += 5;
				} else if (n.goal == 8) {
					h += 8;
				} 
			} else if(n.current == 1) {
				if (n.goal == 0) {
					h += 1;
				} else if (n.goal == 2) {
					h += 1;
				} else if (n.goal == 3) {
					h += 2;
				} else if (n.goal == 4) {
					h += 1;
				} else if (n.goal == 5) {
					h += 2;
				} else if (n.goal == 6) {
					h += 5;
				} else if (n.goal == 7) {
					h += 4;
				} else if (n.goal == 8) {
					h += 5;
				} 
				
			} else if(n.current == 2) {
				if (n.goal == 0) {
					h += 4;
				} else if (n.goal == 1) {
					h += 1;
				} else if (n.goal == 3) {
					h += 5;
				} else if (n.goal == 4) {
					h += 2;
				} else if (n.goal == 5) {
					h += 1;
				} else if (n.goal == 6) {
					h += 8;
				} else if (n.goal == 7) {
					h += 5;
				} else if (n.goal == 8) {
					h += 4;
				} 
			} else if(n.current == 3) {
				if (n.goal == 0) {
					h += 1;
				} else if (n.goal == 1) {
					h += 2;
				} else if (n.goal == 2) {
					h += 5;
				} else if (n.goal == 4) {
					h += 1;
				} else if (n.goal == 5) {
					h += 4;
				} else if (n.goal == 6) {
					h += 1;
				} else if (n.goal == 7) {
					h += 2;
				} else if (n.goal == 8) {
					h += 5;
				} 
				
			} else if(n.current == 4) {
				if (n.goal == 0) {
					h += 2;
				} else if (n.goal == 1) {
					h += 1;
				} else if (n.goal == 2) {
					h += 2;
				} else if (n.goal == 3) {
					h += 1;
				} else if (n.goal == 5) {
					h += 1;
				} else if (n.goal == 6) {
					h += 2;
				} else if (n.goal == 7) {
					h += 1;
				} else if (n.goal == 8) {
					h += 2;
				} 
			} else if(n.current == 5) {
				if (n.goal == 0) {
					h += 5;
				} else if (n.goal == 1) {
					h += 2;
				} else if (n.goal == 2) {
					h += 1;
				} else if (n.goal == 3) {
					h += 4;
				} else if (n.goal == 4) {
					h += 1;
				} else if (n.goal == 6) {
					h += 5;
				} else if (n.goal == 7) {
					h += 2;
				} else if (n.goal == 8) {
					h += 1;
				} 		
			} else if(n.current == 6) {
				if (n.goal == 0) {
					h += 4;
				} else if (n.goal == 1) {
					h += 5;
				} else if (n.goal == 2) {
					h += 8;
				} else if (n.goal == 3) {
					h += 1;
				} else if (n.goal == 4) {
					h += 2;
				} else if (n.goal == 5) {
					h += 5;
				} else if (n.goal == 7) {
					h += 1;
				} else if (n.goal == 8) {
					h += 4;
				} 
				
			} else if(n.current == 7) {
				if (n.goal == 0) {
					h += 5;
				} else if (n.goal == 1) {
					h += 4;
				} else if (n.goal == 2) {
					h += 5;
				} else if (n.goal == 3) {
					h += 2;
				} else if (n.goal == 4) {
					h += 1;
				} else if (n.goal == 5) {
					h += 2;
				} else if (n.goal == 6) {
					h += 1;
				} else if (n.goal == 8) {
					h += 1;
				}
			} else if(n.current == 8) {
				if (n.goal == 0) {
					h += 8;
				} else if (n.goal == 1) {
					h += 5;
				} else if (n.goal == 2) {
					h += 4;
				} else if (n.goal == 3) {
					h += 5;
				} else if (n.goal == 4) {
					h += 2;
				} else if (n.goal == 5) {
					h += 1;
				} else if (n.goal == 6) {
					h += 4;
				} else if (n.goal == 7) {
					h += 1;
				}
			}
			//linearConflict(n);
		}
		//System.out.println("Time to complete: " + (double)(System.nanoTime() - s)/1000000000.0 + " seconds");
	}
	
	private void linearConflict(Node n) {
		boolean conflict = false;
		for (Node n2 : nodes) {
			if (n.current == 0) {
				if (n.goal == 1 || n.goal == 2) {
					if ((n2.current == 1 || n2.current == 2) && (n2.goal == 0 || n2.goal == 1)) {
						conflict = true;
					}
				}
			} else if (n.current == 1) {
				if (n.goal == 2) {
					if(n2.current == 2 && n2.goal < 2) {
						conflict = true;
					}
				}
			} else if (n.current == 2) {
				if (n.goal < 2) {
					if (n2.current < 2 && n2.goal == 2) {
						conflict = true;
					}
				}
			} else if (n.current == 3) {
				if (n.goal == 4 || n.goal == 5) {
					if ((n2.current == 4 || n2.current == 5) && (n2.goal == 3 || n2.goal == 4)) {
						conflict = true;
					}
				}
			} else if (n.current == 4) {
				if (n.goal == 5) {
					if(n2.current == 5 && (n2.goal == 3 || n2.goal == 4)) {
						conflict = true;
					}
				}
			} else if (n.current == 5) {
				if (n.goal == 3 || n.goal == 4) {
					if ((n2.current == 3 || n2.current == 4) && n2.goal == 5) {
						conflict = true;
					}
				}
			} else if (n.current == 6) {
				if (n.goal == 7 || n.goal == 8) {
					if ((n2.current == 7 || n2.current == 8) && (n2.goal == 6 || n2.goal == 7)) {
						conflict = true;
					}
				}
			} else if (n.current == 7) {
				if (n.goal == 8) {
					if(n2.current == 8 && (n2.goal == 6 || n2.goal == 7)) {
						conflict = true;
					}
				}
			} else if (n.current == 8) {
				if (n.goal == 6 || n.goal == 7) {
					if ((n2.current == 6 || n2.current == 7) && n2.goal == 8) {
						conflict = true;
					}
				}
			}
			if (conflict) {
				h += 2;
				//break;
			}
		}
		
	}
	/**
	 * Counts inversions of the start board measured against the goal board.
	 * The non-blank tiles are read in their current board order, and each one is
	 * replaced by its goal index. An inversion is a pair that appears in the
	 * opposite order in the goal. On a 3x3 board the goal is reachable only when
	 * this count is even, whatever the goal layout is.
	 */
	public int countInversions() {
		int[] goalByPosition = new int[nodes.size()];
		Arrays.fill(goalByPosition, -1);
		for (Node n : nodes) {
			if (n.num != 0) {
				goalByPosition[n.current] = n.goal;
			}
		}
		
		int inversions = 0;
		for (int i = 0; i < goalByPosition.length; i++) {
			if (goalByPosition[i] < 0) {
				continue;
			}
			for (int j = i + 1; j < goalByPosition.length; j++) {
				if (goalByPosition[j] >= 0 && goalByPosition[i] > goalByPosition[j]) {
					inversions++;
				}
			}
		}
		
		return inversions;
	}
	
	public boolean isSolvable() {
		return countInversions() % 2 == 0;
	}

	@Override
	public int compareTo(Graph o) {
		if (f < o.f) {
			return -1 ;
		} else if (f > o.f) {
			return 1;
		} else {
			if (steps < o.steps) {
				return -1;
			} else if (steps > o.steps) {
				return 1;
			} else {
				return 1;
			}
		}
	}
	
	@Override
	public String toString() {
		String[] in = new String[nodes.size()];
		
		if (nodes.isEmpty()) {
			return "empty graph";
		}
		for (Node n : nodes) {
			in[n.current] = Integer.toString(n.num);
		}
		String moved = (parent == null) ? "Start" : "Moved tile: " + nodeChanged;
		return String.format("\nMove #: " + steps + "\n--------------\nG:" + steps + 
				"\nH:" + h + "\nF:" + f + "\n--------\n%s %s %s  |\n%s %s %s  |   " + moved + "\n%s %s %s  |\n--------", in[0], in[1], in[2], in[3], in[4], in[5], in[6], in[7], in[8]);
	}
	
}
