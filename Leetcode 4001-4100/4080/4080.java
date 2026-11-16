// Leetcode 4080: Design Bus Seat Booking System
// https://leetcode.com/problems/design-bus-seat-booking-system/
// Solved on 16th of November, 2026
class Solution {

    private final byte[] seatCost;
    private int totalTime;
    private int bookedCount;

    public BusBooking(int n) {
        this.seatCost = new byte[4 * n];
        this.totalTime = 0;
        this.bookedCount = 0;
    }
    
    public void toggle(String seat) {
        int col = seat.charAt(0) - 'A';
        int row = 0;
        for (int i = 1; i < seat.length(); i++) {
            row = row * 10 + (seat.charAt(i) - '0');
        }
        int index = (row - 1) * 4 + col;

        if (seatCost[index] > 0) {
            totalTime -= seatCost[index];
            seatCost[index] = 0;
            bookedCount--;
        } else {
            byte cost = 1;
            if (col == 0 && seatCost[index + 1] > 0) {
                cost = 3;
            } else if (col == 3 && seatCost[index - 1] > 0) {
                cost = 3;
            }
            seatCost[index] = cost;
            totalTime += cost;
            bookedCount++;
        }
    }

    public int getTotalTime() {
        return totalTime;
    }

    public int getMinTime() {
        return bookedCount;
    }
}