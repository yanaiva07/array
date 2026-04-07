package task2;



import java.util.Arrays;

public class DynamicIntArray implements DynamicArray {
    private int[] data = new int[10];
    private int size = 0;

    public int size() {
        return this.size;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public boolean contains(int element) {
        for(int i = 0; i < this.size; ++i) {
            if (this.data[i] == element) {
                return true;
            }
        }

        return false;
    }

    private void expandArray() {
        int newCapacity = this.data.length * 2;
        int[] newData = new int[newCapacity];
        System.arraycopy(this.data, 0, newData, 0, this.size);
        this.data = newData;
        System.out.println("Массив расширен до " + this.data.length);
    }

    public boolean add(int e) {
        if (this.data.length == this.size) {
            this.expandArray();
        }

        this.data[this.size] = e;
        ++this.size;
        return true;
    }

    public boolean containsAll(DynamicArray c) {
        if (c == null) {
            throw new IllegalArgumentException("Коллекция не может быть null");
        } else {
            for(int i = 0; i < c.size(); ++i) {
                if (!this.contains(c.get(i))) {
                    return false;
                }
            }

            return true;
        }
    }

    public boolean addAll(DynamicArray c) {
        if (c == null) {
            throw new IllegalArgumentException("Коллекция не может быть null");
        } else {
            int countAdd = c.size();
            if (countAdd == 0) {
                return false;
            } else {
                if (countAdd + this.size > this.data.length) {
                    this.expandArray();
                }

                for(int i = 0; i < countAdd; ++i) {
                    this.data[this.size + i] = c.get(i);
                }

                this.size += countAdd;
                return true;
            }
        }
    }

    public boolean addAll(int index, DynamicArray c) {
        if (index >= 0 && index < this.size) {
            if (c == null) {
                throw new IllegalArgumentException("Коллекция не может быть null");
            } else {
                int countAdd = c.size();
                if (countAdd == 0) {
                    return false;
                } else {
                    if (countAdd + this.size > this.data.length) {
                        this.expandArray();
                    }

                    for(int i = this.size - 1; i >= index; --i) {
                        this.data[i + countAdd] = this.data[i];
                    }

                    for(int i = 0; i < countAdd; ++i) {
                        this.data[index + i] = c.get(i);
                    }

                    this.size += countAdd;
                    return true;
                }
            }
        } else {
            throw new IndexOutOfBoundsException("Индекс " + index + " " +
                    "вне границ. Допустимые индексы: 0.." + (this.size - 1));
        }
    }

    public boolean removeAll(DynamicArray c) {
        if (c == null) {
            throw new IllegalArgumentException("Коллекция не может быть null");
        } else if (!c.isEmpty() && this.size != 0) {
            boolean change = false;

            for(int i = 0; i < this.size; ++i) {
                if (c.contains(this.data[i])) {
                    this.remove(i);
                    change = true;
                    --i;
                }
            }

            return change;
        } else {
            return false;
        }
    }

    public boolean retainAll(DynamicArray c) {
        if (c == null) {
            throw new IllegalArgumentException("Коллекция не может быть null");
        } else if (!c.isEmpty() && this.size != 0) {
            boolean change = false;

            for(int i = 0; i < this.size; ++i) {
                if (!c.contains(this.data[i])) {
                    this.remove(i);
                    change = true;
                    --i;
                }
            }

            return change;
        } else {
            return false;
        }
    }

    public void sort() {
        Arrays.sort(this.data, 0, this.size);
    }

    public void clear() {
        this.size = 0;
    }

    public int get(int index) {
        if (index >= 0 && index < this.size) {
            return this.data[index];
        } else {
            throw new IndexOutOfBoundsException("Индекс " + index +
                    " вне границ. Допустимые индексы: 0.." + (this.size - 1));
        }
    }

    public int set(int index, int element) {
        if (index >= 0 && index < this.size) {
            int previousElement = this.data[index];
            this.data[index] = element;
            return previousElement;
        } else {
            throw new IndexOutOfBoundsException("Индекс " + index +
                    " вне границ. Допустимые индексы: 0.." + (this.size - 1));
        }
    }

    public void add(int index, int element) {
        if (index >= 0 && index <= this.size) {
            if (this.size == this.data.length) {
                this.expandArray();
            }

            for(int i = this.size; i > index; --i) {
                this.data[i] = this.data[i - 1];
            }

            this.data[index] = element;
            ++this.size;
        } else {
            throw new IndexOutOfBoundsException("Индекс " + index +
                    " вне границ. Допустимые индексы: 0.." + (this.size - 1));
        }
    }

    public int remove(int index) {
        if (index >= 0 && index < this.size) {
            int removeElement = this.data[index];

            for(int i = index; i < this.size - 1; ++i) {
                this.data[i] = this.data[i + 1];
            }

            --this.size;
            return removeElement;
        } else {
            throw new IndexOutOfBoundsException("Индекс " + index + " " +
                    "вне границ. Допустимые индексы: 0.." + (this.size - 1));
        }
    }

    public int indexOf(int element) {
        for(int i = 0; i < this.size; ++i) {
            if (this.data[i] == element) {
                return i;
            }
        }

        return -1;
    }

    public int lastIndexOf(int element) {
        for(int i = this.size - 1; i >= 0; --i) {
            if (this.data[i] == element) {
                return i;
            }
        }

        return -1;
    }

    public String toString() {
        if (this.size == 0) {
            return "[]";
        } else {
            StringBuilder sb = new StringBuilder("[");

            for(int i = 0; i < this.size; ++i) {
                sb.append(this.data[i]);
                if (i < this.size - 1) {
                    sb.append(", ");
                }
            }

            sb.append("]");
            return sb.toString();
        }
    }
}
