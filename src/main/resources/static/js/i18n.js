const translations = {
    es: {
        // Login Page
        "login.title": "WorkInX 🌸",
        "login.subtitle": "¡Accede a tu panel de control súper lindo! ✨",
        "login.email_label": "Correo electrónico ✉️",
        "login.email_placeholder": "ejemplo@correo.com",
        "login.password_label": "Contraseña 🔑",
        "login.password_placeholder": "••••••••",
        "login.btn_submit": "✦ Ingresar ✨",
        "login.divider": "o",
        "login.btn_register": "⊕ Registrarse 🧸",
        "login.demo_title": "🍡 Credenciales de prueba:",
        "login.demo_email": "Correo:",
        "login.demo_password": "Contraseña:",
        "login.alert_logout": "¡Sesión cerrada! Vuelve pronto 🎀",
        "login.alert_expired": "Tu sesión expiró. ¡Ingresa de nuevo! 🍡",

        // Registro Page
        "register.title": "Nueva Cuenta 🌸",
        "register.subtitle": "¡Únete a WorkInX y gestiona tus ofertas! 🎀",
        "register.name_label": "Nombre completo 🧸",
        "register.name_placeholder": "Tu nombre completo",
        "register.email_label": "Correo electrónico ✉️",
        "register.email_placeholder": "empresa@ejemplo.com",
        "register.password_label": "Contraseña 🔑",
        "register.password_placeholder": "Mínimo 4 caracteres",
        "register.btn_submit": "✦ Registrarme ✨",
        "register.btn_back": "← Ya tengo cuenta 🍭",

        // Panel Page
        "panel.role_empresa": "Empresa",
        "panel.account_id": "ID de Cuenta 🎀",
        "panel.email_label": "Correo electrónico ✉️",
        "panel.btn_reg_company": "🏢 &nbsp;Registrar empresa 🍡",
        "panel.btn_pub_vacancy": "✦ &nbsp;Publicar vacante ✨",
        "panel.btn_logout": "✕ &nbsp;Cerrar sesión",
        "panel.view_console": "Ver consola JSON 🧸",
        "panel.json_companies": "JSON: Todas las empresas",
        "panel.json_session": "JSON: Sesión actual",
        "panel.my_companies": "Mis Empresas 🏢",
        "panel.loading_companies": "Cargando empresas...",
        "panel.no_companies": "No tienes empresas registradas. Comienza registrando una. 🍡",
        "panel.my_vacancies": "Mis Vacantes publicadas ✨",
        "panel.loading_vacancies": "Cargando vacantes...",
        "panel.no_vacancies": "No has publicado vacantes. ¡Publica tu primera oferta! 🌸",
        "panel.toast_delete_success": "Vacante eliminada ✨",
        "panel.confirm_delete": "¿Estás seguro de que deseas eliminar esta vacante? 🧸",
        "panel.btn_edit": "Editar ✏️",
        "panel.btn_delete": "🗑️ Eliminar",
        "panel.badge_open": "abierta",
        "panel.badge_closed": "cerrada",

        // Vacante Form
        "vacante.title_new": "Publicar Vacante 🌸",
        "vacante.title_edit": "Editar Vacante 🌸",
        "vacante.subtitle": "¡Completa los detalles de tu linda oferta de empleo! 🍡",
        "vacante.company_label": "Empresa emisora 🏢",
        "vacante.company_placeholder": "Selecciona la empresa correspondiente",
        "vacante.title_label": "Título de la oferta 🍡",
        "vacante.title_placeholder": "Ej. Senior Frontend Developer (React)",
        "vacante.location_label": "Ubicación 📍",
        "vacante.location_placeholder": "Ej. Medellín, Colombia o Remoto",
        "vacante.salary_label": "Salario / Rango Salarial 💰",
        "vacante.salary_placeholder": "Ej. $4,000 - $5,500 USD / Mes",
        "vacante.contract_label": "Tipo de contrato 💼",
        "vacante.contract_placeholder": "Selecciona una opción",
        "vacante.contract_remoto": "Remoto 100%",
        "vacante.contract_presencial": "Presencial",
        "vacante.contract_hibrido": "Híbrido",
        "vacante.status_label": "Estado de la oferta 🎀",
        "vacante.status_open": "Abierta (Visible)",
        "vacante.status_closed": "Cerrada (Oculta)",
        "vacante.desc_label": "Descripción de la vacante 📝",
        "vacante.desc_placeholder": "Detalla los requisitos de la vacante, perfil, tecnologías, beneficios, etc.",
        "vacante.btn_submit_new": "✦ Publicar vacante ✨",
        "vacante.btn_submit_edit": "✦ Actualizar vacante ✨",
        "vacante.btn_back": "← Volver al panel 🍭",

        // Empresa Form
        "empresa.title": "Registrar Empresa 🌸",
        "empresa.subtitle": "¡Completa los datos de tu empresa para comenzar! 🧸",
        "empresa.name_label": "Nombre de la empresa 🍭",
        "empresa.name_placeholder": "Ej. Tech Solutions S.A.S.",
        "empresa.address_label": "Dirección 📍",
        "empresa.address_placeholder": "Calle 123 # 45-67",
        "empresa.phone_label": "Teléfono de contacto 📞",
        "empresa.phone_placeholder": "+57 300 123 4567",
        "empresa.industry_label": "Industria 🍡",
        "empresa.industry_placeholder": "Ej. Tecnología, Salud, Educación",
        "empresa.web_label": "Sitio web (opcional) ✉️",
        "empresa.web_placeholder": "https://www.miempresa.com",
        "empresa.employees_label": "Rango de empleados 👥",
        "empresa.employees_placeholder": "Selecciona una opción",
        "empresa.class_label": "Clasificación 🎀",
        "empresa.class_placeholder": "Selecciona una opción",
        "empresa.entity_label": "Tipo de entidad ✨",
        "empresa.entity_placeholder": "Selecciona una opción",
        "empresa.terms_label": "Acepto los términos y condiciones y la política de privacidad",
        "empresa.terms_link1": "términos y condiciones",
        "empresa.terms_link2": "política de privacidad",
        "empresa.btn_submit": "✦ Registrar empresa ✨",
        "empresa.btn_back": "← Volver al panel 🍭",
    },
    en: {
        // Login Page
        "login.title": "WorkInX 🌸",
        "login.subtitle": "Access your super cute control panel! ✨",
        "login.email_label": "Email Address ✉️",
        "login.email_placeholder": "example@email.com",
        "login.password_label": "Password 🔑",
        "login.password_placeholder": "••••••••",
        "login.btn_submit": "✦ Log In ✨",
        "login.divider": "or",
        "login.btn_register": "⊕ Register 🧸",
        "login.demo_title": "🍡 Demo Credentials:",
        "login.demo_email": "Email:",
        "login.demo_password": "Password:",
        "login.alert_logout": "Logged out! Come back soon 🎀",
        "login.alert_expired": "Your session expired. Please log in again! 🍡",

        // Registro Page
        "register.title": "New Account 🌸",
        "register.subtitle": "Join WorkInX and manage your offers! 🎀",
        "register.name_label": "Full Name 🧸",
        "register.name_placeholder": "Your full name",
        "register.email_label": "Email Address ✉️",
        "register.email_placeholder": "company@example.com",
        "register.password_label": "Password 🔑",
        "register.password_placeholder": "Minimum 4 characters",
        "register.btn_submit": "✦ Register ✨",
        "register.btn_back": "← Already have an account 🍭",

        // Panel Page
        "panel.role_empresa": "Company",
        "panel.account_id": "Account ID 🎀",
        "panel.email_label": "Email Address ✉️",
        "panel.btn_reg_company": "🏢 &nbsp;Register Company 🍡",
        "panel.btn_pub_vacancy": "✦ &nbsp;Publish Vacancy ✨",
        "panel.btn_logout": "✕ &nbsp;Log Out",
        "panel.view_console": "View JSON Console 🧸",
        "panel.json_companies": "JSON: All Companies",
        "panel.json_session": "JSON: Current Session",
        "panel.my_companies": "My Companies 🏢",
        "panel.loading_companies": "Loading companies...",
        "panel.no_companies": "No companies registered. Start by registering one. 🍡",
        "panel.my_vacancies": "My Published Vacancies ✨",
        "panel.loading_vacancies": "Loading vacancies...",
        "panel.no_vacancies": "No vacancies published yet. Post your first offer! 🌸",
        "panel.toast_delete_success": "Vacancy deleted ✨",
        "panel.confirm_delete": "Are you sure you want to delete this vacancy? 🧸",
        "panel.btn_edit": "Edit ✏️",
        "panel.btn_delete": "🗑️ Delete",
        "panel.badge_open": "open",
        "panel.badge_closed": "closed",

        // Vacante Form
        "vacante.title_new": "Publish Vacancy 🌸",
        "vacante.title_edit": "Edit Vacancy 🌸",
        "vacante.subtitle": "Complete the details of your lovely job offer! 🍡",
        "vacante.company_label": "Issuing Company 🏢",
        "vacante.company_placeholder": "Select the corresponding company",
        "vacante.title_label": "Offer Title 🍡",
        "vacante.title_placeholder": "E.g. Senior Frontend Developer (React)",
        "vacante.location_label": "Location 📍",
        "vacante.location_placeholder": "E.g. Medellín, Colombia or Remote",
        "vacante.salary_label": "Salary / Range 💰",
        "vacante.salary_placeholder": "E.g. $4,000 - $5,500 USD / Month",
        "vacante.contract_label": "Contract Type 💼",
        "vacante.contract_placeholder": "Select an option",
        "vacante.contract_remoto": "Remote 100%",
        "vacante.contract_presencial": "On-site",
        "vacante.contract_hibrido": "Hybrid",
        "vacante.status_label": "Offer Status 🎀",
        "vacante.status_open": "Open (Visible)",
        "vacante.status_closed": "Closed (Hidden)",
        "vacante.desc_label": "Job Description 📝",
        "vacante.desc_placeholder": "Detail requirements, profile, tech stack, benefits, etc.",
        "vacante.btn_submit_new": "✦ Publish vacancy ✨",
        "vacante.btn_submit_edit": "✦ Update vacancy ✨",
        "vacante.btn_back": "← Back to panel 🍭",

        // Empresa Form
        "empresa.title": "Register Company 🌸",
        "empresa.subtitle": "Complete your company profile to start! 🧸",
        "empresa.name_label": "Company Name 🍭",
        "empresa.name_placeholder": "E.g. Tech Solutions S.A.S.",
        "empresa.address_label": "Address 📍",
        "empresa.address_placeholder": "Street 123 # 45-67",
        "empresa.phone_label": "Contact Phone 📞",
        "empresa.phone_placeholder": "+57 300 123 4567",
        "empresa.industry_label": "Industry 🍡",
        "empresa.industry_placeholder": "E.g. Tech, Health, Education",
        "empresa.web_label": "Website (optional) ✉️",
        "empresa.web_placeholder": "https://www.mycompany.com",
        "empresa.employees_label": "Employee Range 👥",
        "empresa.employees_placeholder": "Select an option",
        "empresa.class_label": "Classification 🎀",
        "empresa.class_placeholder": "Select an option",
        "empresa.entity_label": "Entity Type ✨",
        "empresa.entity_placeholder": "Select an option",
        "empresa.terms_label": "I accept the terms and conditions and the privacy policy",
        "empresa.terms_link1": "terms and conditions",
        "empresa.terms_link2": "privacy policy",
        "empresa.btn_submit": "✦ Register company ✨",
        "empresa.btn_back": "← Back to panel 🍭",
    },
    ru: {
        // Login Page
        "login.title": "WorkInX 🌸",
        "login.subtitle": "Войдите в свою супермилую панель управления! ✨",
        "login.email_label": "Электронная почта ✉️",
        "login.email_placeholder": "primer@pochta.com",
        "login.password_label": "Пароль 🔑",
        "login.password_placeholder": "••••••••",
        "login.btn_submit": "✦ Войти ✨",
        "login.divider": "или",
        "login.btn_register": "⊕ Регистрация 🧸",
        "login.demo_title": "🍡 Демо-данные для входа:",
        "login.demo_email": "Почта:",
        "login.demo_password": "Пароль:",
        "login.alert_logout": "Сеанс завершен! Возвращайтесь скорее 🎀",
        "login.alert_expired": "Время сеанса истекло. Войдите снова! 🍡",

        // Registro Page
        "register.title": "Новый аккаунт 🌸",
        "register.subtitle": "Присоединяйтесь к WorkInX и управляйте вакансиями! 🎀",
        "register.name_label": "Полное имя 🧸",
        "register.name_placeholder": "Ваше полное имя",
        "register.email_label": "Электронная почта ✉️",
        "register.email_placeholder": "kompaniya@primer.com",
        "register.password_label": "Пароль 🔑",
        "register.password_placeholder": "Минимум 4 символа",
        "register.btn_submit": "✦ Зарегистрироваться ✨",
        "register.btn_back": "← Уже есть аккаунт 🍭",

        // Panel Page
        "panel.role_empresa": "Компания",
        "panel.account_id": "ID Аккаунта 🎀",
        "panel.email_label": "Электронная почта ✉️",
        "panel.btn_reg_company": "🏢 &nbsp;Регистрация компании 🍡",
        "panel.btn_pub_vacancy": "✦ &nbsp;Опубликовать вакансию ✨",
        "panel.btn_logout": "✕ &nbsp;Выйти",
        "panel.view_console": "Показать консоль JSON 🧸",
        "panel.json_companies": "JSON: Все компании",
        "panel.json_session": "JSON: Текущий сеанс",
        "panel.my_companies": "Мои Компании 🏢",
        "panel.loading_companies": "Загрузка компаний...",
        "panel.no_companies": "У вас нет зарегистрированных компаний. Зарегистрируйте первую. 🍡",
        "panel.my_vacancies": "Мои Вакансии ✨",
        "panel.loading_vacancies": "Загрузка вакансий...",
        "panel.no_vacancies": "Вы еще не опубликовали вакансий. Добавьте первую! 🌸",
        "panel.toast_delete_success": "Вакансия удалена ✨",
        "panel.confirm_delete": "Вы уверены, что хотите удалить эту вакансию? 🧸",
        "panel.btn_edit": "Изменить ✏️",
        "panel.btn_delete": "🗑️ Удалить",
        "panel.badge_open": "открыта",
        "panel.badge_closed": "закрыта",

        // Vacante Form
        "vacante.title_new": "Опубликовать вакансию 🌸",
        "vacante.title_edit": "Редактировать вакансию 🌸",
        "vacante.subtitle": "Заполните детали вашего милого предложения работы! 🍡",
        "vacante.company_label": "Компания-работодатель 🏢",
        "vacante.company_placeholder": "Выберите соответствующую компанию",
        "vacante.title_label": "Название вакансии 🍡",
        "vacante.title_placeholder": "Напр. Senior Frontend Developer (React)",
        "vacante.location_label": "Местоположение 📍",
        "vacante.location_placeholder": "Напр. Медельин, Колумбия или Удаленно",
        "vacante.salary_label": "Зарплата / Диапазон 💰",
        "vacante.salary_placeholder": "Напр. $4000 - $5500 USD / Месяц",
        "vacante.contract_label": "Тип договора 💼",
        "vacante.contract_placeholder": "Выберите вариант",
        "vacante.contract_remoto": "Удаленная работа 100%",
        "vacante.contract_presencial": "В офисе",
        "vacante.contract_hibrido": "Гибридный график",
        "vacante.status_label": "Статус предложения 🎀",
        "vacante.status_open": "Открыта (Видна всем)",
        "vacante.status_closed": "Закрыта (Скрыта)",
        "vacante.desc_label": "Описание вакансии 📝",
        "vacante.desc_placeholder": "Подробно опишите требования, стек технологий, бенефиты и т. д.",
        "vacante.btn_submit_new": "✦ Опубликовать вакансию ✨",
        "vacante.btn_submit_edit": "✦ Обновить вакансию ✨",
        "vacante.btn_back": "← Назад в панель 🍭",

        // Empresa Form
        "empresa.title": "Регистрация компании 🌸",
        "empresa.subtitle": "Заполните профиль вашей компании для старта! 🧸",
        "empresa.name_label": "Название компании 🍭",
        "empresa.name_placeholder": "Напр. Tech Solutions S.A.S.",
        "empresa.address_label": "Адрес 📍",
        "empresa.address_placeholder": "Улица 123 # 45-67",
        "empresa.phone_label": "Контактный телефон 📞",
        "empresa.phone_placeholder": "+57 300 123 4567",
        "empresa.industry_label": "Отрасль 🍡",
        "empresa.industry_placeholder": "Напр. Технологии, Здоровье, Образование",
        "empresa.web_label": "Сайт (необязательно) ✉️",
        "empresa.web_placeholder": "https://www.mycompany.com",
        "empresa.employees_label": "Количество сотрудников 👥",
        "empresa.employees_placeholder": "Выберите вариант",
        "empresa.class_label": "Классификация 🎀",
        "empresa.class_placeholder": "Выберите вариант",
        "empresa.entity_label": "Тип организации ✨",
        "empresa.entity_placeholder": "Выберите вариант",
        "empresa.terms_label": "Я принимаю условия использования и политику конфиденциальности",
        "empresa.terms_link1": "условия использования",
        "empresa.terms_link2": "политику конфиденциальности",
        "empresa.btn_submit": "✦ Зарегистрировать компанию ✨",
        "empresa.btn_back": "← Назад в панель 🍭",
    },
    zh: {
        // Login Page
        "login.title": "WorkInX 🌸",
        "login.subtitle": "登录您超可爱的控制面板！ ✨",
        "login.email_label": "电子邮箱 ✉️",
        "login.email_placeholder": "example@email.com",
        "login.password_label": "密码 🔑",
        "login.password_placeholder": "••••••••",
        "login.btn_submit": "✦ 登录 ✨",
        "login.divider": "或",
        "login.btn_register": "⊕ 注册 🧸",
        "login.demo_title": "🍡 测试登录凭证：",
        "login.demo_email": "邮箱：",
        "login.demo_password": "密码：",
        "login.alert_logout": "您已登出！欢迎下次再来 🎀",
        "login.alert_expired": "您的会话已过期。请重新登录！ 🍡",

        // Registro Page
        "register.title": "创建新账户 🌸",
        "register.subtitle": "加入 WorkInX 并管理您的职位！ 🎀",
        "register.name_label": "真实姓名 🧸",
        "register.name_placeholder": "您的姓名",
        "register.email_label": "电子邮箱 ✉️",
        "register.email_placeholder": "company@example.com",
        "register.password_label": "密码 🔑",
        "register.password_placeholder": "最少 4 位字符",
        "register.btn_submit": "✦ 注册 ✨",
        "register.btn_back": "← 已有账号？登录 🍭",

        // Panel Page
        "panel.role_empresa": "企业账号",
        "panel.account_id": "账户 ID 🎀",
        "panel.email_label": "电子邮箱 ✉️",
        "panel.btn_reg_company": "🏢 &nbsp;注册企业信息 🍡",
        "panel.btn_pub_vacancy": "✦ &nbsp;发布新职位 ✨",
        "panel.btn_logout": "✕ &nbsp;退出登录",
        "panel.view_console": "查看 JSON 控制台 🧸",
        "panel.json_companies": "JSON: 所有企业",
        "panel.json_session": "JSON: 当前会话",
        "panel.my_companies": "我的企业 🏢",
        "panel.loading_companies": "正在加载企业信息...",
        "panel.no_companies": "暂无注册企业。从创建一个企业开始吧。 🍡",
        "panel.my_vacancies": "已发布的职位 ✨",
        "panel.loading_vacancies": "正在加载职位信息...",
        "panel.no_vacancies": "尚未发布任何职位。发布您的第一个职位吧！ 🌸",
        "panel.toast_delete_success": "职位已删除 ✨",
        "panel.confirm_delete": "您确定要删除此职位吗？ 🧸",
        "panel.btn_edit": "编辑 ✏️",
        "panel.btn_delete": "🗑️ 删除",
        "panel.badge_open": "开放中",
        "panel.badge_closed": "已关闭",

        // Vacante Form
        "vacante.title_new": "发布新职位 🌸",
        "vacante.title_edit": "编辑职位 🌸",
        "vacante.subtitle": "完善您可爱的职位招聘详情！ 🍡",
        "vacante.company_label": "发布企业 🏢",
        "vacante.company_placeholder": "选择对应的企业",
        "vacante.title_label": "职位名称 🍡",
        "vacante.title_placeholder": "例如: 资深前端开发工程师 (React)",
        "vacante.location_label": "工作地点 📍",
        "vacante.location_placeholder": "例如: 麦德林, 哥伦比亚 或 远程办公",
        "vacante.salary_label": "薪资待遇 / 范围 💰",
        "vacante.salary_placeholder": "例如: 每月 $4,000 - $5,500 美元",
        "vacante.contract_label": "合同类型 💼",
        "vacante.contract_placeholder": "请选择一个选项",
        "vacante.contract_remoto": "100% 远程办公",
        "vacante.contract_presencial": "现场办公",
        "vacante.contract_hibrido": "混合办公",
        "vacante.status_label": "招聘状态 🎀",
        "vacante.status_open": "开放 (公开展示)",
        "vacante.status_closed": "关闭 (隐藏)",
        "vacante.desc_label": "职位描述 📝",
        "vacante.desc_placeholder": "详述招聘要求、任职资格、技术栈、福利待遇等",
        "vacante.btn_submit_new": "✦ 发布职位 ✨",
        "vacante.btn_submit_edit": "✦ 更新职位 ✨",
        "vacante.btn_back": "← 返回控制面板 🍭",

        // Empresa Form
        "empresa.title": "注册企业信息 🌸",
        "empresa.subtitle": "完善您的公司档案以开始！ 🧸",
        "empresa.name_label": "公司名称 🍭",
        "empresa.name_placeholder": "例如: Tech Solutions S.A.S.",
        "empresa.address_label": "公司地址 📍",
        "empresa.address_placeholder": "Calle 123 # 45-67",
        "empresa.phone_label": "联系电话 📞",
        "empresa.phone_placeholder": "+57 300 123 4567",
        "empresa.industry_label": "行业类别 🍡",
        "empresa.industry_placeholder": "例如: 互联网、医疗、教育",
        "empresa.web_label": "官方网站 (可选) ✉️",
        "empresa.web_placeholder": "https://www.mycompany.com",
        "empresa.employees_label": "员工人数范围 👥",
        "empresa.employees_placeholder": "请选择一个选项",
        "empresa.class_label": "企业规模 🎀",
        "empresa.class_placeholder": "请选择一个选项",
        "empresa.entity_label": "企业性质 ✨",
        "empresa.entity_placeholder": "请选择一个选项",
        "empresa.terms_label": "我同意服务条款与隐私政策",
        "empresa.terms_link1": "服务条款",
        "empresa.terms_link2": "隐私政策",
        "empresa.btn_submit": "✦ 注册企业 ✨",
        "empresa.btn_back": "← 返回控制面板 🍭",
    }
};

// Guardar idioma por defecto en localStorage
let currentLang = localStorage.getItem('lang') || 'es';

function changeLanguage(lang) {
    if (!translations[lang]) return;
    currentLang = lang;
    localStorage.setItem('lang', lang);
    applyTranslations();
}

function applyTranslations() {
    const langData = translations[currentLang];
    
    // Traducir textos usando data-i18n
    document.querySelectorAll('[data-i18n]').forEach(el => {
        const key = el.getAttribute('data-i18n');
        if (langData[key]) {
            // Si el elemento es un input o textarea que traduce texto dinámico
            if (el.tagName === 'INPUT' && el.type === 'submit') {
                el.value = langData[key];
            } else {
                // Para mantener el HTML interior si tiene sub-tags (como enlaces en los términos)
                // Pero si no tiene, reemplazamos texto simple
                if (el.querySelector('a') === null) {
                    el.innerText = langData[key];
                } else {
                    // Traducciones complejas con links (como aceptación de términos)
                    if (key === 'empresa.terms_label') {
                        // Reconstrucción del texto con sus links correspondientes
                        const termsHref = el.querySelector('a:nth-child(1)').getAttribute('href');
                        const privacyHref = el.querySelector('a:nth-child(2)').getAttribute('href');
                        if (currentLang === 'es') {
                            el.innerHTML = `Acepto los <a href="${termsHref}">términos y condiciones</a> y la <a href="${privacyHref}">política de privacidad</a>`;
                        } else if (currentLang === 'en') {
                            el.innerHTML = `I accept the <a href="${termsHref}">terms and conditions</a> and the <a href="${privacyHref}">privacy policy</a>`;
                        } else if (currentLang === 'ru') {
                            el.innerHTML = `Я принимаю <a href="${termsHref}">условия использования</a> и <a href="${privacyHref}">политику конфиденциальности</a>`;
                        } else if (currentLang === 'zh') {
                            el.innerHTML = `我同意<a href="${termsHref}">服务条款</a>与<a href="${privacyHref}">隐私政策</a>`;
                        }
                    }
                }
            }
        }
    });

    // Traducir placeholders usando data-i18n-placeholder
    document.querySelectorAll('[data-i18n-placeholder]').forEach(el => {
        const key = el.getAttribute('data-i18n-placeholder');
        if (langData[key]) {
            el.setAttribute('placeholder', langData[key]);
        }
    });

    // Traducir opciones de select usando data-i18n-text
    document.querySelectorAll('option[data-i18n]').forEach(el => {
        const key = el.getAttribute('data-i18n');
        if (langData[key]) {
            el.innerText = langData[key];
        }
    });

    // Marcar botón activo de idioma
    document.querySelectorAll('.lang-btn').forEach(btn => {
        if (btn.getAttribute('data-lang') === currentLang) {
            btn.classList.add('active');
        } else {
            btn.classList.remove('active');
        }
    });

    // Evento personalizado por si otras partes del código necesitan reaccionar (ej. panel.html AJAX lists)
    document.dispatchEvent(new CustomEvent('languageChanged', { detail: currentLang }));
}

// Inyección del selector de idioma flotante
function injectLanguageSelector() {
    // Si ya existe, no duplicarlo
    if (document.querySelector('.lang-selector-floating')) return;

    // Crear estilos de selector flotante
    const style = document.createElement('style');
    style.innerHTML = `
        .lang-selector-floating {
            position: fixed;
            top: 20px;
            right: 20px;
            display: flex;
            gap: 6px;
            background: rgba(255, 255, 255, 0.9);
            border: 2px solid rgba(216, 180, 254, 0.6);
            padding: 6px 10px;
            border-radius: 20px;
            box-shadow: 0 8px 24px rgba(168, 85, 247, 0.08);
            z-index: 9999;
            backdrop-filter: blur(10px);
        }
        .lang-btn {
            background: none;
            border: none;
            font-size: 18px;
            cursor: pointer;
            transition: transform 0.2s ease, background-color 0.2s ease;
            padding: 4px;
            width: 32px;
            height: 32px;
            display: flex;
            align-items: center;
            justify-content: center;
            border-radius: 50%;
        }
        .lang-btn:hover {
            transform: scale(1.25);
            background: rgba(168, 85, 247, 0.1);
        }
        .lang-btn.active {
            background: rgba(168, 85, 247, 0.2) !important;
            border: 1px solid rgba(168, 85, 247, 0.4);
            transform: scale(1.1);
        }
        @media (max-width: 600px) {
            .lang-selector-floating {
                top: 10px;
                right: 10px;
                padding: 4px 6px;
            }
            .lang-btn {
                font-size: 15px;
                width: 26px;
                height: 26px;
            }
        }
    `;
    document.head.appendChild(style);

    // Crear el contenedor de idioma flotante
    const container = document.createElement('div');
    container.className = 'lang-selector-floating';
    container.innerHTML = `
        <button class="lang-btn" data-lang="es" onclick="changeLanguage('es')" title="Español">🇪🇸</button>
        <button class="lang-btn" data-lang="en" onclick="changeLanguage('en')" title="English">🇺🇸</button>
        <button class="lang-btn" data-lang="ru" onclick="changeLanguage('ru')" title="Русский">🇷🇺</button>
        <button class="lang-btn" data-lang="zh" onclick="changeLanguage('zh')" title="中文">🇨🇳</button>
    `;
    document.body.appendChild(container);
}

// Ejecutar al cargar la página
document.addEventListener('DOMContentLoaded', () => {
    injectLanguageSelector();
    applyTranslations();
});
