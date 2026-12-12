class Solution {
    public List<Integer> getRow(int rowIndex) {
    int row = rowIndex;
    List<Integer> result = new ArrayList<>();
    long value = 1;

    result.add((int) value); // First value is 1

    for (int i = 1; i <= row; i++) {
        value = value * (row - i + 1) / i;
        result.add((int) value);
    }

    return result;
        
    }
}