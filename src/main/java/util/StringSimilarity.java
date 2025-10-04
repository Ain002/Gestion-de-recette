package util;

public class StringSimilarity {
    
    /**
     * Calcule la distance de Levenshtein entre deux chaînes
     */
    public static int levenshteinDistance(String s1, String s2) {
        int[][] dp = new int[s1.length() + 1][s2.length() + 1];
        
        for (int i = 0; i <= s1.length(); i++) {
            dp[i][0] = i;
        }
        for (int j = 0; j <= s2.length(); j++) {
            dp[0][j] = j;
        }
        
        for (int i = 1; i <= s1.length(); i++) {
            for (int j = 1; j <= s2.length(); j++) {
                if (s1.charAt(i-1) == s2.charAt(j-1)) {
                    dp[i][j] = dp[i-1][j-1];
                } else {
                    dp[i][j] = 1 + Math.min(dp[i-1][j-1], Math.min(dp[i-1][j], dp[i][j-1]));
                }
            }
        }
        return dp[s1.length()][s2.length()];
    }
    
    /**
     * Calcule le pourcentage de similarité (0-100%)
     */
    public static double calculateSimilarity(String s1, String s2) {
        if (s1.equals(s2)) return 100.0;
        
        int maxLength = Math.max(s1.length(), s2.length());
        if (maxLength == 0) return 100.0;
        
        int distance = levenshteinDistance(s1.toLowerCase(), s2.toLowerCase());
        return (1.0 - (double) distance / maxLength) * 100;
    }
    
    /**
     * Vérifie si deux mots sont similaires (seuil par défaut 70%)
     */
    public static boolean areSimilar(String s1, String s2) {
        return areSimilar(s1, s2, 70.0);
    }
    
    /**
     * Vérifie si deux mots sont similaires avec un seuil personnalisé
     */
    public static boolean areSimilar(String s1, String s2, double threshold) {
        return calculateSimilarity(s1, s2) >= threshold;
    }
}