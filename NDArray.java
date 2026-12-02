
public class NDArray {
    private int[] dimensions;
    private int[] data;
    public NDArray(int... dimensions) {
        if (dimensions == null || dimensions.length == 0) {
            throw new IllegalArgumentException(
                "At least one dimension is required."
            );
        }
        this.dimensions = new int[dimensions.length];
        long totalSize = 1;
        for (int i = 0; i < dimensions.length; i++) {
            if (dimensions[i] <= 0) {
                throw new IllegalArgumentException(
                    "Dimensions must be positive."
                );
            }
            totalSize *= dimensions[i];
            if (totalSize > Integer.MAX_VALUE) {
                throw new IllegalArgumentException(
                    "Array size is too large."
                );
            }
            this.dimensions[i] = dimensions[i];
        }
        data = new int[(int) totalSize];
    }
    public void assign(int[] coordinates, int value) {
        int offset = calculateOffset(coordinates);
        data[offset] = value;
    }
    public int read(int... coordinates) {
        int offset = calculateOffset(coordinates);
        return data[offset];
    }
    private int calculateOffset(int[] coordinates) {
        if (coordinates == null) {
            throw new IllegalArgumentException(
                "Coordinates cannot be null."
            );
        }
        if (coordinates.length != dimensions.length) {
            throw new IllegalArgumentException(
                "Number of coordinates must match dimensions."
            );
        }
        int offset = 0;
        for (int i = 0; i < dimensions.length; i++) {
            if (coordinates[i] < 0 ||
                coordinates[i] >= dimensions[i]) {

                throw new IndexOutOfBoundsException(
                    "Coordinate is out of bounds at dimension " + i
                );
            }
            offset = offset * dimensions[i] + coordinates[i];
        }
        return offset;
    }
    public static void main(String[] args) {
        NDArray array1D = new NDArray(5);
        array1D.assign(new int[]{2}, 100);
        System.out.println("1D: " + array1D.read(2));
        NDArray array2D = new NDArray(3, 4);
        array2D.assign(new int[]{1, 2}, 50);
        array2D.assign(new int[]{2, 3}, 90);
        System.out.println("2D: " + array2D.read(1, 2));
        System.out.println("2D: " + array2D.read(2, 3));
        NDArray array3D = new NDArray(2, 3, 4);
        array3D.assign(new int[]{1, 2, 3}, 200);
        array3D.assign(new int[]{0, 1, 2}, 300);
        System.out.println("3D: " + array3D.read(1, 2, 3));
        System.out.println("3D: " + array3D.read(0, 1, 2));
        try {
            array2D.read(3, 0);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            array3D.read(1, 2);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            NDArray invalidArray = new NDArray(3, 0, 4);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}