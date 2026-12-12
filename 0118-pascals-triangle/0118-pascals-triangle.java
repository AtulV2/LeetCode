class Solution {
    public List<List<Integer>> generate(int numRows) {

        List<List<Integer>> triangle =  new ArrayList<>();

        for(int rowIndex = 0; rowIndex < numRows ; rowIndex++){
            List<Integer> row = new ArrayList<>();


            for(int i = 0; i <= rowIndex ; i++){
                row.add(1);
            }

            if(rowIndex > 0){

                List<Integer> preRow = triangle.get(rowIndex - 1);
                for(int i = 1; i < rowIndex; i++){

                    row.set(i, preRow.get(i) + preRow.get(i - 1));

                }
            }

        triangle.add(row);
            
        }


        return triangle;
        
    }
}