// Topological Sorting(Graphs)
// Topo sort give the items in order but we also have to satisfy the condn-->
// items that belong to the same group are next to each other in the sorted list..
// Group ka bhi indegree bana linga -->> To know the Group ordering.
// Then hum items ko append karenga groups mm..

//T.C: O(n + m + E), where E = total number of dependencies, i.e. the sum of beforeItems[i].size()
//S.C: O(n + m + E)
class Solution {
    private List<Integer> topoSort(Map<Integer, List<Integer>> adj, int[] indegree){
        Queue<Integer> que = new LinkedList<>();
        for(int i = 0; i < indegree.length; i++){
            if(indegree[i] == 0){
                que.add(i);
            }
        }

        List<Integer> result = new ArrayList<>();
        while(!que.isEmpty()){
            Integer curr = que.remove();
            result.add(curr);

            for(Integer v : adj.get(curr)){
                indegree[v]--;

                if(indegree[v] == 0){
                    que.add(v);
                }
            }
        }

        return result.size() == adj.size() ? result : new ArrayList<>();
    }

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Starting steps(assigining groups to loners)
        for(int i = 0; i < n; i++){
            if(group[i] == -1){
                group[i] = m++;
            }
        }

        //Step-1 (Make itemsGraph and itemIndegree)
        Map<Integer, List<Integer>> itemGraph = new HashMap<>();
        int[] itemIndegree = new int[n];
        for(int i = 0; i < n; i++){
            itemGraph.put(i, new ArrayList<>());
        }

        //Step-2 (Make groupGrapd and groupIndegree)
        Map<Integer, List<Integer>> groupGraph = new HashMap<>();
        int[] groupIndegree = new int[m];
        for(int i = 0; i < m; i++){
            groupGraph.put(i, new ArrayList<>());
        }

        //Fill those graphs and indegree
        for(int i = 0; i < n; i++){
            for(int prev : beforeItems.get(i)){

                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                if(group[i] != group[prev]){
                    int prevItemGroup = group[prev];
                    int currItemGroup = group[i];

                    groupGraph.get(prevItemGroup).add(currItemGroup);       //prevItemGroup ----> currItemGroup
                    groupIndegree[currItemGroup]++;
                }
            }
        }

        //Step - Topo sort call 
        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree);
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree);

        Map<Integer, List<Integer>> groupToItemsInOrder = new HashMap<>();
        for(int item : itemOrder){
            int itemGroup = group[item];
            groupToItemsInOrder.computeIfAbsent(itemGroup, k-> new ArrayList<>()).add(item);
        }

        List<Integer> answerList = new ArrayList<>();
        for(int groupIndex : groupOrder){
            answerList.addAll(groupToItemsInOrder.getOrDefault(groupIndex, new ArrayList<>()));
        }

        return answerList.stream().mapToInt(Integer :: intValue).toArray();
    }
}



// ---STEPS---

// item graph , item indegree
// group graph, group indegree
// dono ko topolig.. sort-->
// items order, group order.
// iterate on item order & append in orders.