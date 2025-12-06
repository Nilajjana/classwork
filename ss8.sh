echo "enter two numbers to find their mod"
read num1 num2
res=$(echo "$num1%$num2" | bc)
echo "the modulus of the numbers are $res"
