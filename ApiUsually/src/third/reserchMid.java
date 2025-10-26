package third;

public class reserchMid {
    public static void main(String[] args) {

        int[] nums = new int[10];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = i + 1;
        }
        int reserchNum = 3;
//        二分查找法
        /*优化了查找的效率
        要查找的数为num,比较num与mid对应的值哪个大，
        mid = (min + max) / 2
        num在mid右边,舍弃含mid以及左边的数,即（min = mid+1）
        num在mid左边,舍弃含mid以及右边的数,即（max = mid-1）
         */
        int min = 0;
        int max = nums.length - 1;
        int mid = (min + max) / 2;
        int index=-1;
//        选用while循环，因为不知道循环次数,当min大于max时就表明已经查询完了，可能没有这个数
        while(min <= max){
            if (nums[mid]>reserchNum){
                max = mid - 1;
                mid = (min + max) / 2;
            }else if (nums[mid]<reserchNum){
                min = mid + 1;
                mid = (min + max) / 2;
            }else {
                index = mid;
                break;
            }
        }
        System.out.println(index);
    }
}
