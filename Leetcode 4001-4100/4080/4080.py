# Leetcode 4080: Design Bus Seat Booking System
# https://leetcode.com/problems/design-bus-seat-booking-system/
# Solved on 16th of November, 2026
class BusBooking:

    def __init__(self, n: int):
        self.seatCosts = {}
        self.totalTime = 0

    def toggle(self, seat: str) -> None:
        if seat in self.seatCosts:
            self.totalTime -= self.seatCosts.pop(seat)
            return

        seatType = seat[0]
        rowLabel = seat[1:]
        seatCost = 1

        if seatType == "A":
            adjacentSeat = "B" + rowLabel
            if adjacentSeat in self.seatCosts:
                seatCost = 3
        elif seatType == "D":
            adjacentSeat = "C" + rowLabel
            if adjacentSeat in self.seatCosts:
                seatCost = 3

        self.seatCosts[seat] = seatCost
        self.totalTime += seatCost

    def getTotalTime(self) -> int:
        return self.totalTime

    def getMinTime(self) -> int:
        return len(self.seatCosts)