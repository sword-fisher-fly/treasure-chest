// src/math.test.ts
import { add, subtract } from '../src/math';

describe('Math functions', () => {
  test('add function', () => {
    expect(add(1, 2)).toBe(3);
    expect(add(-1, -1)).toBe(-2);
  });

  test('subtract function', () => {
    expect(subtract(2, 1)).toBe(1);
    expect(subtract(2, 2)).toBe(0);
    expect(subtract(2, 2)).toBe(1);
  });
});
