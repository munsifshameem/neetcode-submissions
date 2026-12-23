class Solution {
    public boolean isPalindrome(String s) {
		String newStr = "";
				        
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                newStr += c;
            }
        }
        
	    newStr = newStr.toLowerCase();
				
	    int a = 0;
		int b = newStr.length() - 1;
				
		while (a <= b) {
			if (newStr.charAt(a) != newStr.charAt(b) ) {
				return false;
			}
			a++;
			b--;
		}
		return true;
    }
}