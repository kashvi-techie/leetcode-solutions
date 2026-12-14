class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> freq=new HashMap<>();
        for (int num:nums){
            freq.put(num,freq.getOrDefault(num,0)+1);
        }
        List<Integer> fval=new ArrayList<>(freq.values());
        Collections.sort(fval);
        int[] result = new int[k];
        int index = 0;
        for (int i=fval.size()-1;i>fval.size()-k-1;i--){
            Integer intValue = fval.get(i);
            Integer currentKey = null;
            for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
                if (intValue.equals(entry.getValue())) {
                    currentKey = entry.getKey();
                    // Trap Fix: Jo element pehle hi answer me ja chuka hai use dobara mat lo 
                    // (Agar do alag elements ki same frequency ho toh)
                    boolean alreadyAdded = false;
                    for (int x = 0; x < index; x++) {
                        if (result[x] == currentKey) {
                            alreadyAdded = true;
                            break;
                        }
                    }
                    
                    if (!alreadyAdded) {
                        freq.put(currentKey, -1); // Uthaye hue key ki frequency change kar di taaki dobara match na ho
                        break;
                    }
                }
            }
            
            if (currentKey != null) {
                result[index++] = currentKey;
            }
        }
        return result;
    }
}