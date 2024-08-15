package log

type Config struct {
	WriteToFile bool   `mapstructure:"write_to_file"`
	FilePath    string `mapstructure:"file_path"`
	NeedRotate  bool   `mapstructure:"need_rotate"`
	MaxSize     int    `mapstructure:"max_size"`
	MaxAge      int    `mapstructure:"max_age"`
}

func (cfg Config) FillDefaults() Config {
	if cfg.MaxSize == 0 {
		cfg.MaxSize = 100
	}

	if cfg.MaxAge == 0 {
		cfg.MaxAge = 30
	}

	return cfg
}
