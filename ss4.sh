echo "enter two numbers and operator"
read num1 num2 op
res=$(echo "$num1 $op $num2" | bc)
echo "result is $res"
