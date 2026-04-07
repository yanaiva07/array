package task4;

import java.util.Arrays;


public class DynamicIntArray implements DynamicArray {
    private int[] data;
    private int size;
    private final CapacityStrategy strategy;

    //конструктор по умолчанию
    public DynamicIntArray() {
        this(new DoublingStrategy());
    }

    //конструктор со стратегией
    public DynamicIntArray(CapacityStrategy strategy) {
        this.data = new int[10];
        this.size = 0;
        this.strategy = strategy;
    }

    private void expandArray(int requiredCapacity) {
        int oldCapacity = data.length;
        int newCapacity = strategy.calculateNewCapacity(oldCapacity, requiredCapacity);

        int[] newData = new int[newCapacity];
        System.arraycopy(data, 0, newData, 0, size);
        data = newData;

        System.out.println("  ⚡ Расширение: " + oldCapacity + " → " + newCapacity +
                " (стратегия: " + strategy.getClass().getSimpleName() + ")");
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean contains(int element) {
        for (int i = 0; i < size; i++) {
            if (data[i] == element) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean add(int e) {
        if (size == data.length) {
            expandArray(size + 1);
        }
        data[size++] = e;
        return true;
    }

    @Override
    public boolean containsAll(DynamicArray c) {
        if (c == null) {
            throw new IllegalArgumentException("Коллекция не может быть null");
        }
        for (int i = 0; i < c.size(); i++) {
            if (!contains(c.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean addAll(DynamicArray c) {
        if (c == null) {
            throw new IllegalArgumentException("Коллекция не может быть null");
        }
        int countAdd = c.size();
        if (countAdd == 0) {
            return false;
        }
        if (size + countAdd > data.length) {
            expandArray(size + countAdd);
        }
        for (int i = 0; i < countAdd; i++) {
            data[size + i] = c.get(i);
        }
        size += countAdd;
        return true;
    }

    @Override
    public boolean addAll(int index, DynamicArray c) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Индекс " + index +
                    " вне границ. Допустимые индексы: 0.." + size);
        }
        if (c == null) {
            throw new IllegalArgumentException("Коллекция не может быть null");
        }
        int countAdd = c.size();
        if (countAdd == 0) {
            return false;
        }
        if (size + countAdd > data.length) {
            expandArray(size + countAdd);
        }
        // Сдвигаем элементы вправо
        for (int i = size - 1; i >= index; i--) {
            data[i + countAdd] = data[i];
        }
        // Вставляем новые элементы
        for (int i = 0; i < countAdd; i++) {
            data[index + i] = c.get(i);
        }
        size += countAdd;
        return true;
    }

    @Override
    public boolean removeAll(DynamicArray c) {
        if (c == null) {
            throw new IllegalArgumentException("Коллекция не может быть null");
        }
        if (c.isEmpty() || size == 0) {
            return false;
        }
        boolean changed = false;
        for (int i = 0; i < size; i++) {
            if (c.contains(data[i])) {
                remove(i);
                i--;
                changed = true;
            }
        }
        return changed;
    }

    @Override
    public boolean retainAll(DynamicArray c) {
        if (c == null) {
            throw new IllegalArgumentException("Коллекция не может быть null");
        }
        if (c.isEmpty() || size == 0) {
            return false;
        }
        boolean changed = false;
        for (int i = 0; i < size; i++) {
            if (!c.contains(data[i])) {
                remove(i);
                i--;
                changed = true;
            }
        }
        return changed;
    }

    @Override
    public void sort() {
        Arrays.sort(data, 0, size);
    }

    @Override
    public void clear() {
        size = 0;
    }

    @Override
    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс " + index + " вне границ. Допустимые индексы: 0.." + (size - 1));
        }
        return data[index];
    }

    @Override
    public int set(int index, int element) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс " + index + " вне границ. Допустимые индексы: 0.." + (size - 1));
        }
        int oldValue = data[index];
        data[index] = element;
        return oldValue;
    }

    @Override
    public void add(int index, int element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Индекс " + index + " вне границ. Допустимые индексы: 0.." + size);
        }
        if (size == data.length) {
            expandArray(size + 1);
        }
        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }
        data[index] = element;
        size++;
    }

    @Override
    public int remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс " + index + " вне границ. Допустимые индексы: 0.." + (size - 1));
        }
        int removedElement = data[index];
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        size--;
        return removedElement;
    }

    @Override
    public int indexOf(int element) {
        for (int i = 0; i < size; i++) {
            if (data[i] == element) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public int lastIndexOf(int element) {
        for (int i = size - 1; i >= 0; i--) {
            if (data[i] == element) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public String toString() {
        if (size == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(data[i]);
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
    public int getCapacity() {
        return data.length;  //возвращает текущую емкость
    }
}