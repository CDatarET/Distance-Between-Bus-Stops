class Solution:
    def distanceBetweenBusStops(self, distance, start, destination):
        a = sum(distance[min(start, destination):max(start, destination)])
        return min(a, sum(distance) - a)
