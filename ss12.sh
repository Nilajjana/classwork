m1=$1
m2=$2
m3=$3
m4=$4
m5=$5
total=$((m1+m2+m3+m4+m5))
average=$((total/5))
percentage=$((total*100/1000))
echo "Total marks:$total"
echo "Average Marks:$average"
echo "Percentage:$percentage%"
