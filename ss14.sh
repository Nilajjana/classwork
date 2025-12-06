total_seconds=$1
hours=$((total_seconds / 3600))
minutes=$(((total_seconds % 3600) / 60))
seconds=$((total_seconds % 60))
printf "%02d:%02d:%02d\n" $hours $minutes $seconds

