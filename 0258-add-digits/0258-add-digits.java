class Solution 
{
    public int addDigits(int num) 
    {
        if(num <= 9)
        {
            return num;
        }

        int digit = 0;
        int add = 0;

        while(num > 9)
        {
            add = 0;

            while( num != 0)
            {
                digit = num % 10;

                add = digit + add;

                num = num / 10;
            }

            num = add;
        }

        return num;

    }
}