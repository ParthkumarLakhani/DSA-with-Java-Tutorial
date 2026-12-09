package com.dsaWithJava.dsa.linear_binary_search_05.BinaryProblems;

import java.util.ArrayList;
import java.util.List;

// Very Important Problems. Please do more practice
public class BinaryProblems {

    //ceiling num ->  smallest element in array greater or equal to target element
    public int ceilingNum() {

        int[] ary = { -2, -1, 0, 1, 3, 44, 55, 66, 88, 99, 100, 110, 101, 990, 1000 };

        int target = 999;

        int len =  ary.length;

        if(len == 0){
            return -1;
        }
        if ( len == 1 && ary[0] == target ){
            return 0;
        }

        int firstPointer = 0;
        int lastPointer = len - 1;

        int middle = firstPointer + (lastPointer - firstPointer) / 2;;

        while (firstPointer <= lastPointer){
            middle = firstPointer + (lastPointer - firstPointer) / 2;
            if (ary[middle] == target){
                return ary[middle];
            }

            if(target > ary[middle]){
                firstPointer = middle + 1;
            }
            if(ary[middle] > target){
                lastPointer = middle - 1;
            }
        }

         if(ary[middle] > target){
            return ary[middle];
        }

        return -1;
    }

    // floor -> greatest number smaller or= target
    public int floorNum(){
        int[] ary = { -2, -1, 0, 1, 3, 44, 55, 66, 88, 99, 100, 110, 101, 990, 1000 };

        int target = 999;

        int len =  ary.length;

        if(len == 0){
            return -1;
        }
        if ( len == 1 && ary[0] == target ){
            return 0;
        }

        int firstPointer = 0;
        int lastPointer = len - 1;

        int middle = firstPointer + (lastPointer - firstPointer) / 2;

        while (firstPointer <= lastPointer){
            middle = firstPointer + (lastPointer - firstPointer) / 2;
            if (ary[middle] == target){
                return ary[middle];
            }
            if(target > ary[middle]){
                firstPointer = middle + 1;
            }
            if (ary[middle] > target){
                lastPointer = middle - 1;
            }
        }

        return ary[middle - 1];
    }

    //leet code 744
    public char smallLetter(){

        char[] ary = { 'x','x','y','y' };

        char target = 'z';

        int len = ary.length;

        if (len == 0){
            return '0';
        }
        if(len == 1 && ary[0] == target){
            return (char) ary[0] ;
        }

        int firstPointer = 0;
        int lastPointer = len - 1;

        int middle = firstPointer + ( lastPointer - firstPointer ) /2;

        while (firstPointer <= lastPointer){
            middle = firstPointer + ( lastPointer - firstPointer ) /2;

            if ( ary[middle] > target){
                lastPointer = middle - 1;
            }else{
                firstPointer = middle + 1;
            }
        }


        return ary[firstPointer % len] ;
    }


    //leet code 34 brute force
    public ArrayList<Integer> elementFirstAndLastPosition(){

        int[] ary = {};
        int target = 6;

        ArrayList<Integer> list = new ArrayList<>();

        int count = 0;

        int firstPosition = -1;
        int lastPosition = -1;

        for(int i = 0; i<=ary.length -1; i++){
            if(ary[i] == target){
                if(count == 0){
                    firstPosition = i;
                    count++;
                }
                lastPosition = i;
            }
        }

        if(ary.length == 0 || count == 0){
            list.add(-1);
            list.add(-1);
        }else {
            list.add(firstPosition);
            list.add(lastPosition);
        }

        return list;
    }

    // leet code 34
    public int[] elementPosition(int[] ary, int target, boolean findFirstIndex){

        int[] ans = {-1,-1};

        ans[0] = getIndex(ary,target,findFirstIndex);
        if(ans[0] != -1){
            ans[1] = getIndex(ary,target,findFirstIndex);
        }

        return ans;
    }

    public int getIndex(int[] ary, int target, boolean findFirstIndex){

        int ans = -1;

        int firstPointer = 0;
        int lastPointer = ary.length - 1;

        while(firstPointer<=lastPointer){
            int middlePointer = (firstPointer + lastPointer) / 2;

            if(ary[middlePointer] > target){
                lastPointer = middlePointer - 1;
            }
            if(ary[middlePointer] < target){
                firstPointer = middlePointer + 1;
            }
            if(ary[middlePointer] == target){
                ans = middlePointer;
                if(findFirstIndex){
                    lastPointer = middlePointer - 1;
                }else {
                    firstPointer = middlePointer + 1;
                }
            }
        }

        return ans;
    }


    // find position of an element in a sorted array of infinite numbers
    public int getPosition(int[] ary, int target){
        int start = 0;
        int end = 1;

        while (target > ary[end]){
            int newStart = end + 1;
            end = end + (end-start+1) * 2;
            start = newStart;
        }

        return getIndex( ary, target, start, end);
    }

    public int getIndex(int[] ary, int target, int start, int end){

        while(start<=end){
            int mid = (start+end)/2;
            if(ary[mid] > target){
                end = mid - 1;
            }
            if(ary[mid] < target){
                start = mid + 1;
            }
            if(ary[mid] == target){
                return mid;
            }
        }

        return -1;
    }


    //LeetCode 852
    public int peakMountain(int[] ary){

        int max = ary[0];
        int index = 0;

        for (int i = 0; i<= ary.length - 1; i++){
            if(ary[i]>=max){
                max= ary[i];
                index = i;
            }
        }

        return index;
    }

    //LeetCode 852 -> log n
    public int peakIndexInMountainArray(int[] arr) {

        int start = 0;
        int end = arr.length - 1;

        while (start<end){
            // here mid might be an ans but also we have to check condition
            int mid = (start + end) / 2;

            if(arr[mid] > arr[mid+1]){
                //which means you are in desc, this may be the ans but look at left
                //this is why end != mid - 1
                end = mid;
            }else {
                //you are in asc part of ary, bcz we know that mid + 1 > mid
                start = mid + 1;
            }
        }

		/*
		in the end, start == end and pointing to the largest number because of the 2 checks above
		start and end are always trying to find max element in the above 2 checks
		hence, when they are pointing to just one element, that is the max one because that is what the checks say

		more elaboration: at every point of time for start and end, they have the best possible answer till that time
		and if we are saying that only one item is remaining,  hence cuz of above line that is the best possible answer.
		 */
        //you can return start or end cuz both are equal
        return start;
    }


    //LeetCode 1095
    public int findMountainArray(int target, int[] mountainArr) {

        int firstIndex = -1;

        ArrayList<Integer> firstOccurrenceList = new ArrayList<>();

        for (int i = 0; i <= mountainArr.length - 1; i++) {
            if (mountainArr[i] == target){
                firstOccurrenceList.add(i);
            }
        }

        if (!firstOccurrenceList.isEmpty()){
            firstIndex = firstOccurrenceList.getFirst();
        }

        return firstIndex;
    }

    //LeetCode 1095 optimized
    public int findInMountainArray(int target, int[] mountainArr) {
        /*
        Find peak element
        search in the left side ary
        if element not found then search right side
         */

        int peakElement = peakIndexInMountainArray(mountainArr);
        int firstElement = binarySearchOrderAgonist(mountainArr,target,0,peakElement);

        if(firstElement != -1){
            return firstElement;
        }

        return  binarySearchOrderAgonist(mountainArr,target,peakElement+1,mountainArr.length -1);
    }

    //orderAgnosticBinarySearch
    public int binarySearchOrderAgonist(int[] ary, int target, int start, int end){

        boolean isAsc = ary[start] < ary[end];

        while (start <= end){
            int mid = start + ( end - start) / 2;

            if(target == ary[mid]){
                return mid;
            }

            if(isAsc){
                if(ary[mid] > target){
                    end = mid - 1;
                } else if (ary[mid] < target) {
                    start = mid + 1;
                }
            }else {
                if(ary[mid] > target){
                    start = mid + 1;
                } else if (ary[mid] < target) {
                    end = mid - 1;
                }
            }

        }

        return -1;
    }


    //LeetCode 33
    public int getSearch(int[] nums, int target) {

        for (int i = 0; i <= nums.length - 1 ; i++) {
            if (target == nums[i]){
                return i;
            }
        }
        return -1;
    }

    //LeetCode 33 optimized
    public int search(int[] nums, int target){
        int pivot = getPivot(nums);

        //if you don't find the pivot, it means the array is not rotated
        if(pivot == -1){
            return binarySearch(nums,target, 0, nums.length - 1);
        }

        //if pivot is found, you have found 2 asc sorted ary
        if(nums[pivot] == target){
            return pivot;
        }
        if(target >= nums[0]){
            return binarySearch(nums,target,0,pivot-1);
        }

        return binarySearch(nums,target,pivot+1,nums.length-1);
    }

    public int binarySearch(int[] nums, int target, int start, int end){
        while(start <= end){
            int mid  = (start + end)/2;

            if(nums[mid] > target){
                end = mid - 1;
            } else if (target > nums[mid]) {
                start = mid + 1;
            }else {
                return mid;
            }
        }
        return -1;
    }

    // this will not work for duplicate value
    public int getPivot(int[] nums) {

        int start = 0;
        int end = nums.length - 1;

        while(start <= end){
            int mid = (start + end) / 2;

            if(mid < end && nums[mid] > nums[mid+1]){
                return mid;
            }
            if(mid >start && nums[mid-1] > nums[mid]){
                return mid - 1;
            }
            if (nums[start] >= nums[mid]){
                end = mid - 1;
            }else {
                start = mid + 1;
            }
        }

        return -1;
    }

    // this will work for duplicate value
    public int getPivotFromDuplicateValue(int[] nums) {

        int start = 0;
        int end = nums.length - 1;

        while(start <= end){
            int mid = (start + end) / 2;

            if(mid < end && nums[mid] > nums[mid+1]){
                return mid;
            }
            if(mid >start && nums[mid-1] > nums[mid]){
                return mid - 1;
            }

            //if element at middle, start, end are equal then just skip the duplicates
            if(nums[mid] == nums[start] && nums[mid] == nums[end]){
                //skip the duplicate
                //what if these element at start and end were the pivot ?
                //check if start is pivot
                if(nums[start]>nums[start+1]){
                    return start;
                }
                start++;

                //check weather end is pivot
                if(nums[end] < nums[end-1]){
                    return end - 1;
                }
                end--;
            }
            // left side is sorted, so pivot should be in right
            else if (nums[start]<nums[mid]  || (nums[start] == nums[mid] && nums[mid] > nums[end])) {
                start = mid + 1;
            }else {
                end = mid + 1;
            }

        }

        return -1;
    }


    // Find the Rotation count in rotated sorted array
    public int rotationCount(int[] ary){

        int count = getPivot(ary);
        // if count = -1 it means that ary is not rotated
        //rotation of array is nothing but the rotation of start to pivot element. that's why add +1.

        return count + 1;
    }


    //LeetCode 410
    public int splittedArray(int[] nums, int k) {

        return -1;
    }

    //LeetCode 410 optimized
    public int splitArray(int[] nums, int k) {

        return -1;
    }


    // matrix (2D Ary)
    public void searchInMatrix(){

		int[][] ary = {
				{10,20,30,40},
				{15,25,35,45},
				{28,29,37,49},
				{33,34,38,50}
		};
		int target = 37;

		for (int i = 0; i < ary.length; i++) {
			for (int j = 0; j < ary.length; j++) {
				if (ary[i][j] == target){
					System.out.println("Target Present at: "+ i +" " + j);
					break;
				}
			}
		}
//         above code will take n^2


        // since, i know the matrix is sorted(row sorted and column sorted). please try to reduce search comparison.
        for (int i = 0, j = ary.length -1; i <= j; ) {
            if(ary[i][j] == target){
                System.out.println("Target Present at: "+ i +" " + j);
                break;
            }
            if(ary[i][j] > target){
                j--;
            }
            if(target > ary[i][j]){
                i++;
            }
        }
        // now it take n

    }

    //sorted matrix
    public int[] sortedMatrix(int[][] ary, int target){
        // How can you approach
        int rows = ary.length;
        int cols = ary[0].length; // be cautions, matrix may be empty

        if(rows == 1){
            return binarySearchInMatrix(ary,target,0,0,cols -1);
        }

        int rStart = 0;
        int rEnd = rows - 1;
        int cMid = cols / 2;

        // run the loop till 2 rows remaining
        while (rStart< (rEnd - 1)){ //while this is true it will have more than
            int mid = rStart + (rEnd - rStart) / 2;

            if(ary[mid][cMid] == target){
                return new int[]{mid,cMid};
            }
            if(ary[mid][cMid] < target){
                rStart = mid;
            }else {
                rEnd = mid;
            }
        }

        //now we have two rows
        // check weather the target is in the cols of 2 rows
        if(ary[rStart][cMid] == target){
            return new int[]{rStart, cMid};
        }
        if(ary[rStart+1][cMid] == target){
            return new int[]{rStart+1, cMid};
        }

        //search in 1st half
        if(target <= ary[rStart][cMid-1]){
            return binarySearchInMatrix(ary,target,rStart,0,cMid-1);
        }
        //search in 2nd half
        if(target >= ary[rStart][cMid+1] && target <= ary[rStart][cols - 1] ){
            return binarySearchInMatrix(ary,target,rStart,cMid+1,cols-1);
        }
        //search in 3rd half
        if(target <= ary[rStart+1][cMid-1]){
            return binarySearchInMatrix(ary,target,rStart + 1,0,cMid-1);
        }
        //search in 4th half
        if(target <= ary[rStart+1][cMid+1]){
            return binarySearchInMatrix(ary,target,rStart+1,cMid+1,cols-1);
        }


        return new int[]{-1,-1};
    }

    //search in the row provided between the cols provided
    public int[] binarySearchInMatrix(int[][] matrix, int target, int row, int cStart, int cEnd){

        while (cStart<=cEnd){
            int mid = cStart + (cEnd - cStart) / 2;

            if(matrix[row][mid] == target){
                return new int[]{row, mid};
            }
            if(matrix[row][mid] < target){
                cStart = mid + 1;
            }else {
                cEnd = mid - 1;
            }
        }
        return new int[]{-1,-1};
    }


}
