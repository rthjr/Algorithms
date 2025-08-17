 int x = cost[n];
            int y = cost[n] + dataStorage[n][i];
            if (x < y && !visited.contains(i)) {
                return x;
            }