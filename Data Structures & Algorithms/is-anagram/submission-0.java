class Solution {
    public boolean isAnagram(String s, String t) {
        char S[] = s.toCharArray();
        char T[] = t.toCharArray();
        Arrays.sort(S);
        Arrays.sort(T);
        String s1 = new String(S);
        String s2 = new String(T);
        return s1.equals(s2);
         
    }
}
