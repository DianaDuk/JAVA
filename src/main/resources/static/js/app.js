const toast = (() => {
    const el = document.getElementById('toast');
    let timer;
    return (msg) => {
        if (!el) return;
        el.textContent = msg;
        el.classList.add('show');
        clearTimeout(timer);
        timer = setTimeout(() => el.classList.remove('show'), 2400);
    };
})();

async function addCourse(btn) {
    const data = {
        courseId: Number(btn.dataset.id),
        name:     btn.dataset.name,
        url:      btn.dataset.url,
        category: btn.dataset.category || '',
        teachers: btn.dataset.teachers || ''
    };

    try {
        const res = await fetch('/api/my-courses', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(data)
        });

        if (res.ok) {
            btn.textContent = '✓ Додано';
            btn.disabled = true;
            btn.classList.remove('btn-ghost');
            btn.classList.add('btn-primary');
            updateNavCount(1);
            toast('Курс додано до вашого списку');
        }
    } catch {
        toast('Помилка. Спробуйте ще раз.');
    }
}

async function removeCourse(btn) {
    const courseId = btn.dataset.id;
    const card = btn.closest('.course-card');

    try {
        const res = await fetch(`/api/my-courses/${courseId}`, { method: 'DELETE' });

        if (res.ok) {
            card.style.transition = 'opacity .2s, transform .2s';
            card.style.opacity = '0';
            card.style.transform = 'translateY(-4px)';
            setTimeout(() => {
                card.remove();
                updateNavCount(-1);
                checkEmpty();
            }, 200);
            toast('Курс видалено зі списку');
        }
    } catch {
        toast('Помилка. Спробуйте ще раз.');
    }
}

function updateNavCount(delta) {
    const badge = document.querySelector('.nav-badge');
    if (!badge) return;
    const current = parseInt(badge.textContent) || 0;
    const next = Math.max(0, current + delta);
    badge.textContent = next;
    badge.style.display = next === 0 ? 'none' : '';
}

function checkEmpty() {
    const list = document.querySelector('.card-list');
    if (!list) return;
    if (list.children.length === 0) {
        list.innerHTML = `
      <div class="empty-state">
        <div class="empty-icon">📂</div>
        <h3 style="font-weight:500;font-size:1rem">Список порожній</h3>
        <p>Знайдіть курси через пошук і додайте їх сюди</p>
      </div>`;
    }
}

document.addEventListener('DOMContentLoaded', () => {
    const input = document.querySelector('.search-input');
    const spinner = document.querySelector('.spinner-wrap');
    const form = document.querySelector('.search-form');

    if (form && spinner) {
        form.addEventListener('submit', () => {
            if (input && input.value.trim()) {
                spinner.classList.add('visible');
            }
        });
    }

    if (input) {
        input.addEventListener('keydown', (e) => {
            if (e.key === 'Escape') input.value = '';
        });
    }

    document.querySelectorAll('.recent-chip[data-query]').forEach(chip => {
        chip.addEventListener('click', () => {
            if (input) {
                input.value = chip.dataset.query;
                input.focus();
            }
        });
    });
});