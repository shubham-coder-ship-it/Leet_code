class Solution {
    public int[] sortItems(int n, int m, int[] group, java.util.List<java.util.List<Integer>> beforeItems) {
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupId++;
            }
        }

        java.util.List<java.util.List<Integer>> itemGraph = new java.util.ArrayList<>();
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new java.util.ArrayList<>());
        }

        java.util.List<java.util.List<Integer>> groupGraph = new java.util.ArrayList<>();
        int[] groupIndegree = new int[groupId];
        for (int i = 0; i < groupId; i++) {
            groupGraph.add(new java.util.ArrayList<>());
        }

        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;

                if (group[prev] != group[curr]) {
                    groupGraph.get(group[prev]).add(group[curr]);
                    groupIndegree[group[curr]]++;
                }
            }
        }

        java.util.List<Integer> itemOrder = topologicalSort(itemGraph, itemIndegree);
        java.util.List<Integer> groupOrder = topologicalSort(groupGraph, groupIndegree);

        if (itemOrder.isEmpty() || groupOrder.isEmpty()) {
            return new int[0];
        }

        java.util.List<java.util.List<Integer>> orderedGroups = new java.util.ArrayList<>();
        for (int i = 0; i < groupId; i++) {
            orderedGroups.add(new java.util.ArrayList<>());
        }

        for (int item : itemOrder) {
            orderedGroups.get(group[item]).add(item);
        }

        int[] result = new int[n];
        int index = 0;
        for (int grp : groupOrder) {
            for (int item : orderedGroups.get(grp)) {
                result[index++] = item;
            }
        }

        return result;
    }

    private java.util.List<Integer> topologicalSort(java.util.List<java.util.List<Integer>> graph, int[] indegree) {
        java.util.List<Integer> visited = new java.util.ArrayList<>();
        java.util.Queue<Integer> queue = new java.util.ArrayDeque<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            visited.add(curr);

            for (int next : graph.get(curr)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return visited.size() == graph.size() ? visited : new java.util.ArrayList<>();
    }
}
