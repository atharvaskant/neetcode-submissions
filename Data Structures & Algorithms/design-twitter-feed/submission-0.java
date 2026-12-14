class Twitter {

    int count;
    Map<Integer, List<int[]>> tweetMap;
    Map<Integer, Set<Integer>> followMap;

    public Twitter() {
        count = 0;
        tweetMap = new HashMap<>();
        followMap = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {

        tweetMap.computeIfAbsent(userId, k -> new ArrayList<>()).add(new int[]{count--, tweetId});
        
    }
    
    public List<Integer> getNewsFeed(int userId) {
        
        List<Integer> result = new ArrayList<>();

        PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));


        followMap.computeIfAbsent(userId, k -> new HashSet<>()).add(userId);

        for(int followeeId : followMap.get(userId)) {
            if(tweetMap.containsKey(followeeId)) {
                List<int[]> tweets = tweetMap.get(followeeId);
                int index = tweets.size() - 1;
                int[] tweet = tweets.get(index);
                minHeap.add(new int[]{tweet[0], tweet[1], followeeId, index});
            }
        }

        while(!minHeap.isEmpty() && result.size() < 10) {
            int[] curr = minHeap.poll();
            result.add(curr[1]);

            int index = curr[3];
            if(index > 0) {
                int[] tweet = tweetMap.get(curr[2]).get(index - 1);
                minHeap.offer(new int[]{tweet[0], tweet[1], curr[2], index - 1});
            }
        }
        return result;
        
    }
    
    public void follow(int followerId, int followeeId) {
        // A follows B

        followMap.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        // A   unfollows B

        followMap.computeIfPresent(followerId, (k,v) -> {
            v.remove(followeeId);
            return v;
        });
    }


    // we need something to store , user id and their tweets
    // we need something that tells follower of a user


    // getNewsFeed, we will fetch user own post + followers post. Once we got 10 , we sort and return
    // Or, we could maintain a heap data structure which can tell top 10 for a user  We keep pulling from heap till we get 10    posts
}
