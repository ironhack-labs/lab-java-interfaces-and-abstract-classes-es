package com.ironhack;

import com.ironhack.bigdecimal.BigDecimalOperations;
import com.ironhack.cars.Car;
import com.ironhack.cars.Sedan;
import com.ironhack.cars.Truck;
import com.ironhack.cars.UtilityVehicle;
import com.ironhack.intlist.IntArrayList;
import com.ironhack.intlist.IntList;
import com.ironhack.intlist.IntVector;
import com.ironhack.videos.Movie;
import com.ironhack.videos.TvSeries;
import com.ironhack.videos.Video;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // BigDecimal operations
        System.out.println("--- BigDecimal ---");
        System.out.println(BigDecimalOperations.roundToHundredth(new BigDecimal("4.2545")));          // 4.25
        System.out.println(BigDecimalOperations.reverseSignAndRoundToTenth(new BigDecimal("1.2345"))); // -1.2
        System.out.println(BigDecimalOperations.reverseSignAndRoundToTenth(new BigDecimal("-45.67"))); // 45.7

        // Cars
        System.out.println("--- Cars ---");
        List<Car> cars = List.of(
                new Sedan("VIN001", "Toyota", "Camry", 45000),
                new UtilityVehicle("VIN002", "Jeep", "Wrangler", 30000, true),
                new Truck("VIN003", "Ford", "F-150", 60000, 5000.5));
        for (Car car : cars) {
            System.out.println(car.getInfo());
        }

        // Videos
        System.out.println("--- Videos ---");
        List<Video> videos = List.of(
                new TvSeries("Breaking Bad", 47, 62),
                new Movie("Inception", 148, 8.8));
        for (Video video : videos) {
            System.out.println(video.getInfo());
        }

        // IntList
        System.out.println("--- IntList ---");
        IntArrayList arrayList = new IntArrayList();
        IntVector vector = new IntVector();
        for (int i = 0; i < 25; i++) {
            arrayList.add(i);
            vector.add(i);
        }
        System.out.println("IntArrayList: size=" + arrayList.size() + ", capacity=" + arrayList.capacity()
                + ", get(24)=" + arrayList.get(24));
        System.out.println("IntVector:    size=" + vector.size() + ", capacity=" + vector.capacity()
                + ", get(24)=" + vector.get(24));

        IntList list = new IntArrayList();
        list.add(7);
        System.out.println("Via IntList interface: get(0)=" + list.get(0));
    }
}
