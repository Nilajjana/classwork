echo "enter the temperature in degree celsius"
read c
res=$(echo "$c * 9/5 + 32 " | bc)
echo "the result is $res"
