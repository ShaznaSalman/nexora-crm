import { useEffect, useState } from 'react';
import { api, errorMessage } from '../api.js';
import { pretty } from '../format.js';
import Attachments from './Attachments.jsx';

function blank(entity) {
  return Object.fromEntries(entity.fields.map(f => [f.name, f.type === 'boolean' ? false : f.type === 'enum' ? f.values[0] : '']));
}

export function toPayload(entity, values) {
  const out = { ...values };
  for (const f of entity.fields) {
    const v = out[f.name];
    if (f.type === 'number' || f.type === 'int') out[f.name] = v === '' || v === null || v === undefined ? null : Number(v);
    else if (v === '') out[f.name] = null;
  }
  return out;
}

