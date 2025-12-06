a=$1
b=$2
a=$((a+b))
b=$((a-b))
a=$((a-b))
echo "After swapping :a = $a,b = $b"
