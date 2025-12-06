read num1
read num2
res=$(echo "$num1 + $num2" | bc)
echo "$res"
