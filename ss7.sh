echo "entert the base and height of the triangle"
read base height
res=$(echo "($base*$height)/2" | bc)
echo "the area of a triangle is $res"
