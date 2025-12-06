result=$(echo "scale=2; ($1 + $2) / ($3 - $4)" | bc)
echo "Result: $result"
