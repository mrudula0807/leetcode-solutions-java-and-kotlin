class Solution {
    public int numUniqueEmails(String[] emails) {
        
        Set<String> set = new HashSet<String>();

        for(String email : emails){

            int plus = email.indexOf('+');
            int at = email.indexOf('@');

            int end = plus == -1 ? at : plus;

            String local = email.substring(0, end).replace(".", "");
            String domain = email.substring(at);

            set.add(local + domain);
        }

        return set.size();
    }
}
