echo "enter the three sodes of the triangle"
read a b c
s=$(echo "($a+$b+$c)/2" |bc)
res=$(echo "sqrt($s*($s-$a)*($s-$b)*($s-$c))" |bc)
echo "the area of the trangle using herons formula $res"
 
