-- ============================================
-- 粤剧演出信息管理系统 - PostgreSQL 17 完整优化版
-- Canton Opera Performance Information System
-- Database: canton-opera-api (Neon PostgreSQL 17)
-- Created: 2025-01-12
-- ============================================

-- ============================================
-- 第一部分：类型定义
-- ============================================

CREATE TYPE performance_status AS ENUM ('draft', 'published', 'cancelled', 'completed');
CREATE TYPE image_type AS ENUM ('poster', 'scene', 'other');
CREATE TYPE user_role AS ENUM ('admin', 'editor', 'viewer');
CREATE TYPE audit_operation AS ENUM ('insert', 'update', 'delete');

-- ============================================
-- 第二部分：通用函数（自动更新时间戳）
-- ============================================

CREATE OR REPLACE FUNCTION update_updated_at_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- ============================================
-- 第三部分：核心表结构
-- ============================================

-- 1. 城市表
CREATE TABLE cities (
  id SERIAL PRIMARY KEY,
  name VARCHAR(100) NOT NULL UNIQUE,
  province VARCHAR(100),
  description TEXT,
  is_active BOOLEAN DEFAULT TRUE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_city_name ON cities(name);
CREATE INDEX idx_city_is_active ON cities(is_active);

COMMENT ON TABLE cities IS '城市信息表';
COMMENT ON COLUMN cities.name IS '城市名称';
COMMENT ON COLUMN cities.province IS '所在省份';
COMMENT ON COLUMN cities.description IS '城市描述';
COMMENT ON COLUMN cities.is_active IS '是否启用';

-- 2. 用户表（提前创建，因为其他表可能引用）
CREATE TABLE users (
  id SERIAL PRIMARY KEY,
  username VARCHAR(100) NOT NULL UNIQUE,
  email VARCHAR(100) NOT NULL UNIQUE,
  password_hash VARCHAR(255) NOT NULL,
  role user_role DEFAULT 'viewer',
  city_id INT,
  is_active BOOLEAN DEFAULT TRUE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_users_city FOREIGN KEY (city_id) REFERENCES cities(id) ON DELETE SET NULL
);

CREATE INDEX idx_user_username ON users(username);
CREATE INDEX idx_user_email ON users(email);
CREATE INDEX idx_user_role ON users(role);
CREATE INDEX idx_user_city_id ON users(city_id);

COMMENT ON TABLE users IS '用户表（权限管理）';
COMMENT ON COLUMN users.username IS '用户名';
COMMENT ON COLUMN users.email IS '邮箱';
COMMENT ON COLUMN users.role IS '用户角色：admin-管理员，editor-编辑，viewer-查看者';
COMMENT ON COLUMN users.city_id IS '管理的城市ID（NULL表示超级管理员）';

-- 3. 演出场地表
CREATE TABLE venues (
  id SERIAL PRIMARY KEY,
  city_id INT NOT NULL,
  name VARCHAR(255) NOT NULL,
  address VARCHAR(255),
  phone VARCHAR(20),
  capacity INT,
  description TEXT,
  is_active BOOLEAN DEFAULT TRUE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_venues_city FOREIGN KEY (city_id) REFERENCES cities(id) ON DELETE CASCADE,
  CONSTRAINT uk_venues_city_name UNIQUE (city_id, name)
);

CREATE INDEX idx_venue_city_id ON venues(city_id);
CREATE INDEX idx_venue_name ON venues(name);
CREATE INDEX idx_venue_is_active ON venues(is_active);

COMMENT ON TABLE venues IS '演出场地表';
COMMENT ON COLUMN venues.city_id IS '所属城市ID';
COMMENT ON COLUMN venues.capacity IS '容纳人数';

-- 4. 演出团体表
CREATE TABLE troupes (
  id SERIAL PRIMARY KEY,
  name VARCHAR(255) NOT NULL UNIQUE,
  city_id INT,
  description TEXT,
  contact_phone VARCHAR(20),
  contact_email VARCHAR(100),
  established_year INT,
  is_active BOOLEAN DEFAULT TRUE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_troupes_city FOREIGN KEY (city_id) REFERENCES cities(id) ON DELETE SET NULL
);

CREATE INDEX idx_troupe_name ON troupes(name);
CREATE INDEX idx_troupe_city_id ON troupes(city_id);
CREATE INDEX idx_troupe_is_active ON troupes(is_active);

COMMENT ON TABLE troupes IS '演出团体表';
COMMENT ON COLUMN troupes.name IS '团体名称';
COMMENT ON COLUMN troupes.established_year IS '成立年份';

-- 5. 演出作品/剧目表
CREATE TABLE productions (
  id SERIAL PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  description TEXT,
  genre VARCHAR(100),
  duration INT,
  cast_info TEXT,
  director VARCHAR(100),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_production_name ON productions(name);
CREATE INDEX idx_production_genre ON productions(genre);

COMMENT ON TABLE productions IS '演出作品/剧目表';
COMMENT ON COLUMN productions.duration IS '演出时长（分钟）';
COMMENT ON COLUMN productions.cast_info IS '主要演员信息';
COMMENT ON COLUMN productions.director IS '导演';

-- 6. 演出表（核心表）
CREATE TABLE performances (
  id SERIAL PRIMARY KEY,
  city_id INT NOT NULL,
  venue_id INT NOT NULL,
  troupe_id INT NOT NULL,
  production_id INT NOT NULL,
  performance_date DATE NOT NULL,
  start_time TIME NOT NULL,
  end_time TIME,
  ticket_price DECIMAL(10, 2),
  available_seats INT,
  status performance_status DEFAULT 'draft',
  booking_url VARCHAR(500),
  poster_url VARCHAR(500),
  notes TEXT,
  created_by INT,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_performance_city FOREIGN KEY (city_id) REFERENCES cities(id) ON DELETE CASCADE,
  CONSTRAINT fk_performance_venue FOREIGN KEY (venue_id) REFERENCES venues(id) ON DELETE RESTRICT,
  CONSTRAINT fk_performance_troupe FOREIGN KEY (troupe_id) REFERENCES troupes(id) ON DELETE RESTRICT,
  CONSTRAINT fk_performance_production FOREIGN KEY (production_id) REFERENCES productions(id) ON DELETE RESTRICT,
  CONSTRAINT fk_performance_created_by FOREIGN KEY (created_by) REFERENCES users(id) ON DELETE SET NULL
);

CREATE INDEX idx_performance_city_id ON performances(city_id);
CREATE INDEX idx_performance_date ON performances(performance_date);
CREATE INDEX idx_performance_venue_id ON performances(venue_id);
CREATE INDEX idx_performance_troupe_id ON performances(troupe_id);
CREATE INDEX idx_performance_production_id ON performances(production_id);
CREATE INDEX idx_performance_status ON performances(status);
CREATE INDEX idx_performance_date_time ON performances(performance_date, start_time);
CREATE INDEX idx_performance_created_by ON performances(created_by);

COMMENT ON TABLE performances IS '演出信息表（核心表）';
COMMENT ON COLUMN performances.performance_date IS '演出日期';
COMMENT ON COLUMN performances.start_time IS '演出开始时间';
COMMENT ON COLUMN performances.end_time IS '演出结束时间';
COMMENT ON COLUMN performances.ticket_price IS '票价';
COMMENT ON COLUMN performances.available_seats IS '可用座位数';
COMMENT ON COLUMN performances.status IS '状态：draft-草稿，published-已发布，cancelled-已取消，completed-已完成';
COMMENT ON COLUMN performances.booking_url IS '购票链接';
COMMENT ON COLUMN performances.poster_url IS '主海报URL';
COMMENT ON COLUMN performances.created_by IS '创建人用户ID';

-- 7. 演出图片表
CREATE TABLE performance_images (
  id SERIAL PRIMARY KEY,
  performance_id INT NOT NULL,
  image_url VARCHAR(500) NOT NULL,
  image_type image_type DEFAULT 'other',
  display_order INT DEFAULT 0,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_img_performance FOREIGN KEY (performance_id) REFERENCES performances(id) ON DELETE CASCADE
);

CREATE INDEX idx_img_performance_id ON performance_images(performance_id);
CREATE INDEX idx_img_display_order ON performance_images(performance_id, display_order);

COMMENT ON TABLE performance_images IS '演出图片表';
COMMENT ON COLUMN performance_images.image_type IS '图片类型：poster-海报，scene-场景，other-其他';
COMMENT ON COLUMN performance_images.display_order IS '显示顺序';

-- 8. 用户收藏表
CREATE TABLE user_favorites (
  id SERIAL PRIMARY KEY,
  user_id INT NOT NULL,
  performance_id INT NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_fav_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
  CONSTRAINT fk_fav_performance FOREIGN KEY (performance_id) REFERENCES performances(id) ON DELETE CASCADE,
  CONSTRAINT uk_user_favorite UNIQUE (user_id, performance_id)
);

CREATE INDEX idx_fav_user_id ON user_favorites(user_id);
CREATE INDEX idx_fav_performance_id ON user_favorites(performance_id);

COMMENT ON TABLE user_favorites IS '用户收藏表';

-- 9. 操作日志表（审计）
CREATE TABLE audit_logs (
  id SERIAL PRIMARY KEY,
  user_id INT,
  table_name VARCHAR(100),
  record_id INT,
  operation audit_operation,
  old_values JSONB,
  new_values JSONB,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_audit_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL
);

CREATE INDEX idx_audit_user_id ON audit_logs(user_id);
CREATE INDEX idx_audit_created_at ON audit_logs(created_at);
CREATE INDEX idx_audit_table_operation ON audit_logs(table_name, operation);
CREATE INDEX idx_audit_old_values ON audit_logs USING GIN (old_values);
CREATE INDEX idx_audit_new_values ON audit_logs USING GIN (new_values);

COMMENT ON TABLE audit_logs IS '操作日志表（审计跟踪）';
COMMENT ON COLUMN audit_logs.operation IS '操作类型：insert-插入，update-更新，delete-删除';
COMMENT ON COLUMN audit_logs.old_values IS '修改前的值（JSON格式）';
COMMENT ON COLUMN audit_logs.new_values IS '修改后的值（JSON格式）';

-- ============================================
-- 第四部分：触发器（自动更新时间戳）
-- ============================================

CREATE TRIGGER trigger_cities_updated_at
    BEFORE UPDATE ON cities
    FOR EACH ROW
    EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER trigger_users_updated_at
    BEFORE UPDATE ON users
    FOR EACH ROW
    EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER trigger_venues_updated_at
    BEFORE UPDATE ON venues
    FOR EACH ROW
    EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER trigger_troupes_updated_at
    BEFORE UPDATE ON troupes
    FOR EACH ROW
    EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER trigger_productions_updated_at
    BEFORE UPDATE ON productions
    FOR EACH ROW
    EXECUTE FUNCTION update_updated_at_column();

CREATE TRIGGER trigger_performances_updated_at
    BEFORE UPDATE ON performances
    FOR EACH ROW
    EXECUTE FUNCTION update_updated_at_column();

-- ============================================
-- 第五部分：初始数据
-- ============================================

-- 插入城市数据
INSERT INTO cities (name, province, description) VALUES
('广州', '广东省', '粤剧的主要演出地'),
('佛山', '广东省', '粤剧重要演出地'),
('深圳', '广东省', '粤剧演出中心'),
('中山', '广东省', '粤剧文化传承地');

-- 插入演出作品
INSERT INTO productions (name, description, genre, duration) VALUES
('白蛇传', '经典粤剧作品', '传统粤剧', 150),
('红楼梦', '古典文学改编', '传统粤剧', 180),
('刁蛮公主戆驸马', '喜剧粤剧', '现代粤剧', 120),
('粤韵芬芳', '粤剧经典合集', '粤剧', 150);

-- 插入演出团体
INSERT INTO troupes (name, city_id, description, contact_phone) VALUES
('广州粤剧院', 1, '广州市级粤剧表演团体', '020-xxxxxxxx'),
('珠江粤剧团', 1, '专业粤剧演出团队', '020-xxxxxxxx'),
('佛山粤剧团', 2, '佛山地区粤剧表演团体', '0757-xxxxxxxx');

-- 插入演出场地
INSERT INTO venues (city_id, name, address, phone, capacity) VALUES
(1, '广州粤剧艺术中心', '广州市越秀区', '020-xxxxxxxx', 800),
(1, '文化宫大剧院', '广州市越秀区', '020-xxxxxxxx', 1200),
(1, '粤剧院', '广州市海珠区', '020-xxxxxxxx', 600),
(2, '佛山大剧院', '佛山市禅城区', '0757-xxxxxxxx', 1500);

-- ============================================
-- 完成提示
-- ============================================

-- 建表完成！
-- 数据库：canton-opera-api
-- 表数量：9 个核心表
-- 索引：已优化
-- 触发器：自动更新 updated_at
-- 初始数据：已插入城市、剧目、团体、场地
