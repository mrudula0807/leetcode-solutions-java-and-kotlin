class Solution {
    fun numUniqueEmails(emails: Array<String>): Int {
        
        val set = HashSet<String>()

        for(email in emails){

            val plus = email.indexOf('+')
            val at = email.indexOf('@')

            val end = if(plus == -1) at else plus

            val local = email.substring(0, end).replace(".", "")
            val domain = email.substring(at)

            set.add(local + domain)
        }

        return set.size
    }
}
