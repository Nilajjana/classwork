read -p "Enter the number of terms: " n
a=2
b=1
echo "Lucas sequence:"
for (( i=0; i<n; i++ ))
do
    echo -n "$a "
    temp=$((a + b))
    a=$b
    b=$temp
done

