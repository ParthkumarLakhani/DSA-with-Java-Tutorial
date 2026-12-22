package com.dsaWithJava.dsa.bitwise_number_math_10;

import java.util.HashMap;
import java.util.Map;

public class BitWiseNumberMath {
    /*
    XOR (Exclusive OR) in Java
    XOR (^) is a bitwise operator in Java. It compares two bits and returns 1 when the bits are different; otherwise, it returns 0.

    1. XOR Truth Table
        A	B	A ^ B
        0	0	0
        0	1	1
        1	0	1
        1	1	0
    Remember: Same = 0, Different = 1.

    Important XOR Properties
        a ^ 0 = a
        a ^ a = 0
        a ^ 1 = compliment(a)


    Shift Operator
    There are three important shift operators:
        1. Left Shift (<<)
        2. Signed Right Shift (>>)
        3. Unsigned Right Shift (>>>)

    1. Left Shift (<<)
        Left shift moves all bits towards the left by the specified number of positions.
        Rule: Each left shift by one position generally multiplies the number by 2, provided there is no integer overflow.
        ex:
            a = 5
            Binary:  0000 0101

            a << 1:  0000 1010  = 10
            a << 2:  0001 0100  = 20

        Important
            a << 1 = 2.a
            a << n = a.2^n


    2. Right Shift (>>)
        Right shift moves all bits towards the right.
        Rule: Each right shift by one position generally divides the number by 2, rounding towards negative infinity for signed integers.
        ex:
            a = 20
            Binary:  0001 0100

            a >> 1:  0000 1010  = 10
            a >> 2:  0000 0101  = 5

        Important
            a >> n = ⌊a/2^n⌋

        Important: Signed right shift preserves the sign bit. For negative numbers, the leftmost bit is filled with 1.


    3. Unsigned Right Shift (>>>)
        Unsigned right shift moves bits towards the right and fills the empty leftmost positions with 0.

        int a = -8;

        System.out.println(a >> 1);
        System.out.println(a >>> 1);

        -4
        2147483644


        Why different?
        - >> preserves the negative sign.
        - >>> fills the leftmost bits with zero, so the resulting int is positive.

     */

    /* Note
        1001(1)
             every no of except this number, every other is power two which means other than this is always even.
             Hence, this the number where we can determinate if number is 1 mean entire number is odd  and 0 entire number is even.


    here why you take 1.
    we know that if we and(&) with any number with 1, we get that number only. also we know that the and(&) with any number with 0, we get 0.
    We take 1 because its binary representation is 0001. It allows us to check only the last bit (LSB) of a number.

     */

    //please understand this
    public boolean isOdd(int n){
        return (n & 1) == 1;
    }


    //given an ary of numbers in that ary every number appears twice only one number appears once. you have to find that number.
    //brute force
    public int uniqueElement(int[] nums){

        HashMap<Integer, Integer> hashMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if(hashMap.containsKey(nums[i])){
                hashMap.put(nums[i],hashMap.get(nums[i])+1);
            }else {
                hashMap.put(nums[i],1);
            }
        }

        for (Map.Entry<Integer, Integer> entry : hashMap.entrySet()) {
            if(entry.getValue() != 2){
                return entry.getKey();
            }
        }

        return -1;
    }

    //optimized
    public int uniqueEle(int[] nums){
        //XOR all the numbers

        int unique = 0;   //xor properties

        for (int n: nums){
            unique ^= n;
            System.out.println(unique);
        }

        /* here why order is not important ?
        The reason order doesn't matter in XOR is because XOR follows two important mathematical properties: Commutative and Associative.

        1. Commutative Property
            Commutative means changing the order of operands does not change the result.
                A ⊕ B = B ⊕ A
            System.out.println(5 ^ 3); // 6
            System.out.println(3 ^ 5); // 6

        2. Associative Property
            Associative means changing the grouping does not change the result.
                (A ⊕ B) ⊕ C = A ⊕ (B ⊕ C)
            int result1 = (5 ^ 3) ^ 7;
            int result2 = 5 ^ (3 ^ 7);

            System.out.println(result1); // 1
            System.out.println(result2); // 1


        1. a ^ a = 0       // Duplicate cancels itself
        2. a ^ 0 = a       // Zero has no effect
        3. a ^ b = b ^ a   // Order does not matter


        Ex: {2, 3, 4, 3, 2};

        Now mathematically: 2 ^ 3 ^ 4 ^ 3 ^ 2

        Because order doesn't matter, rearrange:    (2 ^ 2) ^ (3 ^ 3) ^ 4

        Apply the duplicate property:   0 ^ 0 ^ 4

        Final answer:   4

         */

        return unique;
    }

    //find ith bit of number
    public int ithBit(int number, int i){

        return -1;
    }


    /*
    Negative form of binary number
    1B = 8 bit

    10 ==>  (0)000101(0)
            MSB      LSB

      LSB - let's weather a number is odd or even.
      MSB(reserved bit) - let's weather a number is positive or negative  (1 represent negative, 0 represent positive)


    -10 ==> ??
        steps
            take compliment of number
            add(+) 1 to it
        this method id also known as 2's compliment

    10   00001010

               1
         11110101
       + 00000001
         11110110

        so, -10 == 11110110 in binary. when stored in 1B data type


    Range of Numbers

    How many number store in 1B ?
        1B means we have 8 bit, in each bit we can store either 0/1.
        Therefore, 2^8
                  = 256 unique numbers we can store.

    But what is the actual value or number we store ?
        we know MSB is used for the identifing +/-.
        Actual number store in n-1. where n is bits
        so, total = 2^7
                  = 128
                  which means 128 number in negative and 128 number in positive.

         so we have -128 to 128 numbers.
         but this is not correct why ? bcz in range -128 to 128 total number is 257. bcz 0 is there as well.
         Think about one more thing, so you have 128 negative numbers. and you have one 0.
            Then How many number are remaning in positive side ?
            127

         Q. is why should you decrease a number from positive side ? not negative ?
            negative of 0 is not negative a negative number. that is why i reduced from positive side.

         therefor actual range is -128 to 127.



        Range Formula For n bits:

          signed (two's complement) integers:      −(2ⁿ⁻¹) to +(2ⁿ⁻¹ − 1)

          unsigned integers: 0 to 2ⁿ − 1

     */

}
