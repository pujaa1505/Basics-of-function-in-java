class comparision {
    public static void main(String[] args) {
        String a = "Hello Java";
        String b = "Pujaa";
        System.out.println("Length: "+ b.length());
        String str1 = " ";
        System.out.println("IsEmpty: "+str1.isEmpty());
        System.out.println("IsBlank: "+str1.isBlank());
        System.out.println("equals: " + a.equals("Hello Java"));
        System.out.println("equalsIgnoreCase: " + a.equalsIgnoreCase("hello java"));
        System.out.println("compareTo: " + a.compareTo("Hello Python"));
        System.out.println("contains: " + a.contains("Java"));
        String str = "  Hello Java Programming  ";
        System.out.println("trim: '" + str.trim() + "'");
        System.out.println("strip: '" + str.strip() + "'");
        System.out.println("toUpperCase: " + str.toUpperCase());
        System.out.println("toLowerCase: " + str.toLowerCase());
        System.out.println("substring(2, 7): " + str.substring(2, 7));
        System.out.println("indexOf 'Java': " + str.indexOf("Java"));
        System.out.println("lastIndexOf 'a': " + str.lastIndexOf('a'));
        System.out.println("charAt(4): " + str.charAt(4));
    }
}