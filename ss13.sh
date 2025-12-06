paisa=$1
rupees=$((paisa / 100))
remaining_paisa=$((paisa % 100))
echo "$paisa paisa = $rupees rupees and $remaining_paisa paisa"

