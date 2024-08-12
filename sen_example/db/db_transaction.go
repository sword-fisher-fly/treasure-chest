package db

import (
	"context"
	"errors"

	"gorm.io/gorm"
)

type Session struct {
	*gorm.DB
}

func NewSession(db *gorm.DB) *Session {
	return &Session{db}
}

func (c *Session) Transaction(ctx context.Context, f func(ctx context.Context) (interface{}, error)) (res interface{}, err error) {
	tx := c.DB.Begin()

	defer func() {
		if r := recover(); r != nil {
			tx.Rollback()

			switch x := r.(type) {
			case string:
				err = errors.New(x)
			case error:
				err = x
			default:
				err = errors.New("unknown panic")
			}
		}
	}()

	err = tx.Error
	if err != nil {
		return nil, err
	}

	res, err = f(ctx)
	if err != nil {
		tx.Rollback()
		return nil, err
	}

	err = tx.Commit().Error
	if err != nil {
		tx.Rollback()
		return nil, err
	}

	return res, nil
}
