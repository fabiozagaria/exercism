public class Lasagna {
    int minMax = 40;
    
    
    public int expectedMinutesInOven() {
        return minMax;
    }

    
    public int remainingMinutesInOven(int min) {
        return expectedMinutesInOven() - min;
    }

    
    public int preparationTimeInMinutes(int strati) {
        return 2 * strati;
    }

    
    public int totalTimeInMinutes(int strati, int min) {
        return min + preparationTimeInMinutes(strati); 
    }
}
