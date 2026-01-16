import java.util.*;

// --- ЧАСТИНА 1: КЛАСИ З ЛАБОРАТОРНОЇ №5 (Варіант C13=9) ---
// Створити узагальнений клас та не менше 3 класів-нащадків.

/**
 * Базовий клас для легкового автомобіля[cite: 60].
 */
abstract class Car {
    private String model;
    private double fuelConsumption;
    private int maxSpeed;

    public Car(String model, double fuelConsumption, int maxSpeed) {
        this.model = model;
        this.fuelConsumption = fuelConsumption;
        this.maxSpeed = maxSpeed;
    }

    public String getModel() { return model; }
    public double getFuelConsumption() { return fuelConsumption; }
    public int getMaxSpeed() { return maxSpeed; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return maxSpeed == car.maxSpeed && 
               Double.compare(car.fuelConsumption, fuelConsumption) == 0 && 
               Objects.equals(model, car.model);
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, fuelConsumption, maxSpeed);
    }

    @Override
    public String toString() {
        return String.format("%s (витрата: %.1f л/100км, швидкість: %d км/год)", 
                             model, fuelConsumption, maxSpeed);
    }
}

class EconomyCar extends Car {
    public EconomyCar(String model, int speed) { super(model, 5.5, speed); }
}

class BusinessCar extends Car {
    public BusinessCar(String model, int speed) { super(model, 8.5, speed); }
}

class SportCar extends Car {
    public SportCar(String model, int speed) { super(model, 14.0, speed); }
}


// --- ЧАСТИНА 2: ВЛАСНА КОЛЕКЦІЯ (Лабораторна №6) ---
// Реалізувати інтерфейс Set (C2=1) з внутрішньою структурою масиву (C3=0).

/**
 * Типізована колекція Set, що використовує масив з початковим розміром 15 
 * та збільшенням на 30%[cite: 73, 74].
 */
public class CarSet implements Set<Car> {
    private Car[] elements;
    private int size = 0;
    private static final int INITIAL_CAPACITY = 15; // 
    private static final double GROWTH_FACTOR = 1.3; // +30% 

    // Реалізувати 3 конструктори.

    /** 1. Порожній конструктор  */
    public CarSet() {
        this.elements = new Car[INITIAL_CAPACITY];
    }

    /** 2. Конструктор з одним об'єктом  */
    public CarSet(Car car) {
        this();
        this.add(car);
    }

    /** 3. Конструктор зі стандартною колекцією  */
    public CarSet(Collection<? extends Car> collection) {
        this();
        this.addAll(collection);
    }

    @Override
    public int size() { return size; }

    @Override
    public boolean isEmpty() { return size == 0; }

    @Override
    public boolean add(Car car) {
        if (car == null) return false;
        if (contains(car)) return false; // Set не допускає дублікатів

        if (size == elements.length) {
            grow();
        }
        elements[size++] = car;
        return true;
    }

    private void grow() {
        int newCapacity = (int) (elements.length * GROWTH_FACTOR);
        elements = Arrays.copyOf(elements, newCapacity);
    }

    @Override
    public boolean contains(Object o) {
        for (int i = 0; i < size; i++) {
            if (Objects.equals(elements[i], o)) return true;
        }
        return false;
    }

    @Override
    public Iterator<Car> iterator() {
        return new Iterator<>() {
            private int cursor = 0;
            @Override public boolean hasNext() { return cursor < size; }
            @Override public Car next() { return elements[cursor++]; }
        };
    }

    @Override
    public boolean addAll(Collection<? extends Car> c) {
        boolean modified = false;
        for (Car car : c) {
            if (add(car)) modified = true;
        }
        return modified;
    }

    @Override
    public void clear() {
        Arrays.fill(elements, 0, size, null);
        size = 0;
    }

    // Решта методів інтерфейсу Set (заглушки для коректної компіляції)
    @Override public boolean remove(Object o) { throw new UnsupportedOperationException(); }
    @Override public boolean containsAll(Collection<?> c) {
        for (Object e : c) if (!contains(e)) return false;
        return true;
    }
    @Override public Object[] toArray() { return Arrays.copyOf(elements, size); }
    @Override public <T> T[] toArray(T[] a) { return (T[]) Arrays.copyOf(elements, size, a.getClass()); }
    @Override public boolean retainAll(Collection<?> c) { throw new UnsupportedOperationException(); }
    @Override public boolean removeAll(Collection<?> c) { throw new UnsupportedOperationException(); }
}


// --- ЧАСТИНА 3: ВИКОНАВЧИЙ МЕТОД ---
// Всі початкові дані задаються у виконавчому методі.

class Lab6Main {
    public static void main(String[] args) {
        try {
            // Створення об'єктів
            Car car1 = new EconomyCar("Renault Logan", 160);
            Car car2 = new BusinessCar("Toyota Camry", 210);
            Car car3 = new SportCar("Porsche 911", 310);

            // Використання колекції
            CarSet myTaxiSet = new CarSet();
            myTaxiSet.add(car1);
            myTaxiSet.add(car2);
            myTaxiSet.add(car3);
            myTaxiSet.add(car1); // Спроба додати дублікат (не додасться)

            System.out.println("Елементи власної колекції CarSet (Set):");
            for (Car car : myTaxiSet) {
                System.out.println(car);
            }

            System.out.println("\nЗагальна кількість унікальних авто: " + myTaxiSet.size());

        } catch (Exception e) {
            System.err.println("Виникла помилка: " + e.getMessage()); // [cite: 76]
        }
    }
}