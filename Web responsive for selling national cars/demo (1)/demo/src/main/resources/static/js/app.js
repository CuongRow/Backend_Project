/* ============================================
   GLOBAL AUTO MARKETPLACE - Interactive JS
   High performance frontend scripts & interactions
   ============================================ */

document.addEventListener('DOMContentLoaded', () => {
    // 1. Navbar Sticky & Scroll Styling
    const navbar = document.getElementById('navbar');
    const handleScroll = () => {
        if (window.scrollY > 30) {
            navbar.classList.add('scrolled');
        } else {
            navbar.classList.remove('scrolled');
        }
    };
    window.addEventListener('scroll', handleScroll);
    handleScroll(); // Check initially

    // 2. Mobile Navigation Menu Toggle
    const navToggle = document.getElementById('nav-toggle');
    const navLinks = document.getElementById('nav-links');
    if (navToggle && navLinks) {
        navToggle.addEventListener('click', () => {
            navLinks.classList.toggle('open');
            // Toggle hamburger animation if needed
            const spans = navToggle.querySelectorAll('span');
            spans.forEach(span => span.classList.toggle('active'));
        });
    }

    // Close menu when clicking outside
    document.addEventListener('click', (e) => {
        if (navLinks && navLinks.classList.contains('open') && 
            !navLinks.contains(e.target) && !navToggle.contains(e.target)) {
            navLinks.classList.remove('open');
        }
    });

    // 3. Scroll Animations (Intersection Observer)
    const animElements = document.querySelectorAll('.fade-in, .slide-left');
    if ('IntersectionObserver' in window) {
        const observer = new IntersectionObserver((entries) => {
            entries.forEach(entry => {
                if (entry.isIntersecting) {
                    entry.target.classList.add('visible');
                    observer.unobserve(entry.target); // Trigger once
                }
            });
        }, { threshold: 0.15 });

        animElements.forEach(el => observer.observe(el));
    } else {
        // Fallback for older browsers
        animElements.forEach(el => el.classList.add('visible'));
    }

    // 4. Toast Notification System
    window.showToast = (message, type = 'success') => {
        const toast = document.getElementById('toast-notification');
        if (!toast) return;

        toast.textContent = message;
        toast.className = 'toast show';
        
        if (type === 'success') {
            toast.classList.add('toast-success');
        } else {
            toast.classList.add('toast-error');
        }

        setTimeout(() => {
            toast.classList.remove('show');
        }, 3500);
    };

    // 5. AJAX Favorites Toggle
    const favButtons = document.querySelectorAll('.vehicle-card-favorite, .btn-favorite-toggle');
    favButtons.forEach(btn => {
        btn.addEventListener('click', async (e) => {
            e.preventDefault();
            e.stopPropagation();
            
            const vehicleId = btn.getAttribute('data-id');
            if (!vehicleId) return;

            try {
                const response = await fetch(`/api/favorites/toggle/${vehicleId}`, {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json',
                        // Include Spring Security CSRF header if present
                        ...getCsrfHeaders()
                    }
                });

                if (response.status === 401) {
                    window.showToast('Please login to manage favorites.', 'error');
                    setTimeout(() => {
                        window.location.href = '/auth/login';
                    }, 1500);
                    return;
                }

                if (!response.ok) throw new Error('Network error');

                const data = await response.json();
                if (data.status === 'success') {
                    if (data.isFavorite) {
                        btn.classList.add('active');
                        // If it's a heart icon, toggle class
                        const icon = btn.querySelector('i');
                        if (icon) {
                            icon.className = 'fa-solid fa-heart';
                            icon.style.color = '#fc5c7d';
                        }
                        window.showToast('Added to favorites!', 'success');
                    } else {
                        btn.classList.remove('active');
                        const icon = btn.querySelector('i');
                        if (icon) {
                            icon.className = 'fa-regular fa-heart';
                            icon.style.color = 'white';
                        }
                        window.showToast('Removed from favorites.', 'success');
                        
                        // If we are on the favorites page, reload after removal
                        if (window.location.pathname === '/favorites') {
                            setTimeout(() => window.location.reload(), 800);
                        }
                    }
                } else {
                    window.showToast(data.message || 'Operation failed.', 'error');
                }
            } catch (err) {
                console.error(err);
                window.showToast('An error occurred. Please try again.', 'error');
            }
        });
    });

    // 6. Compare System Helpers
    window.addToCompare = async (vehicleId) => {
        try {
            const response = await fetch(`/compare/add/${vehicleId}`, {
                method: 'POST',
                headers: { ...getCsrfHeaders() }
            });
            const data = await response.json();
            
            if (data.status === 'success') {
                updateCompareFloat(data.count);
                window.showToast('Vehicle added to compare list!', 'success');
            } else {
                window.showToast(data.message || 'Could not add to comparison.', 'error');
            }
        } catch (err) {
            console.error(err);
            window.showToast('Error adding to comparison.', 'error');
        }
    };

    window.removeFromCompare = async (vehicleId, reload = false) => {
        try {
            const response = await fetch(`/compare/remove/${vehicleId}`, {
                method: 'POST',
                headers: { ...getCsrfHeaders() }
            });
            const data = await response.json();
            
            if (data.status === 'success') {
                updateCompareFloat(data.count);
                window.showToast('Vehicle removed from comparison.', 'success');
                if (reload) {
                    setTimeout(() => window.location.reload(), 800);
                }
            }
        } catch (err) {
            console.error(err);
            window.showToast('Error removing from comparison.', 'error');
        }
    };

    window.clearCompare = async () => {
        try {
            const response = await fetch('/compare/clear', {
                method: 'POST',
                headers: { ...getCsrfHeaders() }
            });
            const data = await response.json();
            if (data.status === 'success') {
                updateCompareFloat(0);
                window.showToast('Comparison cleared.', 'success');
                setTimeout(() => window.location.reload(), 800);
            }
        } catch (err) {
            console.error(err);
            window.showToast('Error clearing comparison.', 'error');
        }
    };

    // Helper to update Compare Floating Button
    const updateCompareFloat = (count) => {
        const floatBtn = document.getElementById('compare-float-btn');
        const countSpan = document.getElementById('compare-float-count');
        
        if (floatBtn && countSpan) {
            if (count > 0) {
                countSpan.textContent = count;
                floatBtn.style.display = 'flex';
            } else {
                floatBtn.style.display = 'none';
            }
        }
    };

    // Load initial compare count from server
    const initCompareCount = () => {
        // Find existing compare items or read cookie/session
        // As a simple approach, we check if the compare page renders a specific meta count
        // Or check comparison state via simple page check
        const compareElements = document.querySelectorAll('.compare-card');
        if (compareElements.length > 0) {
            updateCompareFloat(compareElements.length);
        } else {
            // Check if there is a meta attribute or tag
            const initialCount = document.body.getAttribute('data-compare-count');
            if (initialCount) {
                updateCompareFloat(parseInt(initialCount));
            }
        }
    };
    initCompareCount();

    // 7. Helpers to extract CSRF tokens (Spring Security)
    function getCsrfHeaders() {
        const headers = {};
        const csrfTokenMeta = document.querySelector('meta[name="_csrf"]');
        const csrfHeaderMeta = document.querySelector('meta[name="_csrf_header"]');
        
        if (csrfTokenMeta && csrfHeaderMeta) {
            headers[csrfHeaderMeta.getAttribute('content')] = csrfTokenMeta.getAttribute('content');
        }
        return headers;
    }

    // 8. Range Slider Live Value Update
    const rangeSliders = document.querySelectorAll('input[type="range"]');
    rangeSliders.forEach(slider => {
        const targetId = slider.getAttribute('data-value-target');
        if (targetId) {
            const targetEl = document.getElementById(targetId);
            if (targetEl) {
                const updateSliderVal = () => {
                    const format = slider.getAttribute('data-format') || 'raw';
                    let val = slider.value;
                    if (format === 'currency') {
                        val = new Intl.NumberFormat('en-US', { style: 'currency', currency: 'USD', maximumFractionDigits: 0 }).format(val);
                    } else if (format === 'mileage') {
                        val = parseInt(val).toLocaleString() + ' miles';
                    }
                    targetEl.textContent = val;
                };
                slider.addEventListener('input', updateSliderVal);
                updateSliderVal(); // Set initial
            }
        }
    });

    // 9. Mobile Filter Overlay
    const filterToggleBtn = document.getElementById('filter-toggle-btn');
    const filterSidebar = document.querySelector('.filter-sidebar');
    if (filterToggleBtn && filterSidebar) {
        // Create backdrop overlay
        const overlay = document.createElement('div');
        overlay.className = 'filter-overlay';
        document.body.appendChild(overlay);

        filterToggleBtn.addEventListener('click', () => {
            filterSidebar.classList.add('open');
            overlay.classList.add('open');
        });

        const closeFilter = () => {
            filterSidebar.classList.remove('open');
            overlay.classList.remove('open');
        };

        overlay.addEventListener('click', closeFilter);
        
        // Add a close button inside filter sidebar for mobile
        const closeBtn = document.createElement('button');
        closeBtn.innerHTML = '<i class="fa-solid fa-xmark"></i>';
        closeBtn.className = 'btn btn-outline btn-sm';
        closeBtn.style.cssText = 'position: absolute; top: 15px; right: 15px; display: none;';
        filterSidebar.style.position = 'relative';
        filterSidebar.appendChild(closeBtn);

        // Responsive visibility of filter close button
        const checkCloseBtn = () => {
            if (window.innerWidth <= 1024) {
                closeBtn.style.display = 'block';
            } else {
                closeBtn.style.display = 'none';
            }
        };
        window.addEventListener('resize', checkCloseBtn);
        checkCloseBtn();

        closeBtn.addEventListener('click', closeFilter);
    }
});
