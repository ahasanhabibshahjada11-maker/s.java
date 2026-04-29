<script>
    let tg = window.Telegram.WebApp;
    tg.expand();

    // ইউজারের নাম এবং আইডি সেট করা
    document.getElementById('user-name').innerText = tg.initDataUnsafe.user.first_name || "User";
    document.getElementById('user-id').innerText = "আইডি: " + (tg.initDataUnsafe.user.id || "000000");

    // Monetag লিঙ্ক
    const adLink = "https://omg10.com/4/10942615";

    // ব্যালেন্স লোড করা (আগে থেকে সেভ করা থাকলে সেটা দেখাবে)
    let savedAds = localStorage.getItem('ads_viewed') || 0;
    let savedIncome = localStorage.getItem('total_income') || 0;

    document.getElementById('ads-count').innerText = savedAds;
    document.getElementById('income-count').innerText = savedIncome + " ৳";

    // বিজ্ঞাপন দেখার ফাংশন
    function watchAd() {
        tg.openLink(adLink);
        updateStats();
    }

    // অটো অ্যাডস ফাংশন
    function autoAds() {
        alert("অটো অ্যাডস মোড চালু হচ্ছে...");
        setTimeout(() => {
            tg.openLink(adLink);
            updateStats();
        }, 2000);
    }

    // আয়ের হিসাব আপডেট করার ফাংশন (১ টাকা করে বাড়বে)
    function updateStats() {
        let adsElement = document.getElementById('ads-count');
        let incomeElement = document.getElementById('income-count');

        let currentAds = parseInt(savedAds) + 1;
        let currentIncome = parseInt(savedIncome) + 1; // এখানে ১ টাকা সেট করা হয়েছে

        // স্ক্রিনে আপডেট করা
        adsElement.innerText = currentAds;
        incomeElement.innerText = currentIncome + " ৳";

        // ব্রাউজার মেমোরিতে (LocalStorage) সেভ করা
        savedAds = currentAds;
        savedIncome = currentIncome;
        localStorage.setItem('ads_viewed', currentAds);
        localStorage.setItem('total_income', currentIncome);
    }

    // রিসেট ফাংশন (অপশনাল - যদি জিরো করতে চান)
    function resetStats() {
        if(confirm("আপনি কি সব ডাটা রিসেট করতে চান?")) {
            localStorage.clear();
            location.reload();
        }
    }
</script>
