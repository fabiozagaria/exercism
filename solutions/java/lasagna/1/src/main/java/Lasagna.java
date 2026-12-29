public class Lasagna {
    int minMax = 40;
    int strati = 0;
    // TODO: define the 'expectedMinutesInOven()' method
    public int expectedMinutesInOven() {
        return minMax;
    }

    // TODO: define the 'remainingMinutesInOven()' method
    public int remainingMinutesInOven(int min) {
        return minMax - min;
    }

    // TODO: define the 'preparationTimeInMinutes()' method
    public int preparationTimeInMinutes(int strati) {
        
        return 2 * strati;
    }

    // TODO: define the 'totalTimeInMinutes()' method
    public int totalTimeInMinutes(int strati, int min) {
        return min + (strati * 2); 
    }
}
