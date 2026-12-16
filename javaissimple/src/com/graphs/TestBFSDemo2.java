package com.graphs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TestBFSDemo2 {
	
	private static void bfs(int i ,List<List<Integer>>graph) {
		
		boolean[]visited = new boolean[graph.size()];
		Queue<Integer>Queue= new LinkedList<>();
		
		visited[i]=true;
		Queue.add(i);
		
		while(!Queue.isEmpty()) {
			Integer node= Queue.poll();
			System.out.println(node+" ");
			
			for(int neibhor : graph.get(node)) {
				if(!visited[neibhor]) {
					Queue.add(neibhor);
					visited[neibhor]=true;
				}
			}
		}
		
	}

	public static void main(String[] args) {
		
		List<List<Integer>> graph = new ArrayList<>();
		
		for(int i=0;i<7;i++) {
			graph.add(new ArrayList<>());
		}
		
		graph.get(0).add(1);
		graph.get(0).add(2);
		graph.get(1).add(3);
		graph.get(1).add(4);
		graph.get(2).add(5);
		graph.get(2).add(6);
		
		bfs(0,graph);

	}

}
