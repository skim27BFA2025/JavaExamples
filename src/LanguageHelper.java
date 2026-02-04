public class LanguageHelper {
    public static void greet()
    {
        System.out.println("Hi");
    }

    public String salutation()
    {
        return "Good Morning";
    }

    public static String german(String word)
    {
        return randomArticle()+word;
    }

    public static String randomArticle()
    {
        int n = (int)(Math.random()*3);
        if (n == 0)
        {
            return "der ";
        }
        else if (n ==1)
        {
            return "das ";
        }
        else
        {
            return"die ";
        }
    }
}
