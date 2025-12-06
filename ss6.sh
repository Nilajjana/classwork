echo "enter the area of the circle"
read area
res=$(echo "sqrt($area/3.14)" | bc)
echo "the area is $res"
