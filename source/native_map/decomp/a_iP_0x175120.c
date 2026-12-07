__int64 *__fastcall sub_46EF35C65120(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        __int64 (__fastcall *a6)(),
        void *a7,
        void *a8,
        __int64 (__fastcall *a9)(),
        void *a10,
        void *a11,
        __int64 (__fastcall *a12)(),
        void *a13,
        void *a14,
        __int64 (__fastcall *a15)(),
        void *a16,
        void *a17,
        __int64 (__fastcall *a18)(),
        void *a19,
        void *a20,
        __int64 (__fastcall *a21)(),
        void *a22,
        void *a23,
        __int64 (__fastcall *a24)(),
        void *a25,
        void *a26,
        __int64 (__fastcall *a27)(),
        void *a28,
        void *a29,
        __int64 (__fastcall *a30)(),
        void *a31,
        void *a32,
        __int64 (__fastcall *a33)(),
        void *a34,
        void *a35,
        __int64 (__fastcall *a36)())
{
  __int64 *result; // rax
  __int64 v37; // rdx
  __int64 v38; // rsi
  void *v39; // [rsp+158h] [rbp+20h] BYREF

  result = a2;
  v37 = *a3;
  if ( *a3 != 0 )
  {
    v38 = *result;
    if ( *result != 0 )
    {
      v39 = &unk_46EF43E2F4EC;
      a5 = &unk_46EF43E2E210;
      a6 = sub_46EF3B3BB550;
      a7 = &unk_46EF43E2E717;
      a8 = &unk_46EF43E2E570;
      a9 = sub_46EF3B3BC270;
      a10 = &unk_46EF43E2E8A2;
      a11 = &unk_46EF43E2E570;
      a12 = sub_46EF3B3C2650;
      a13 = &unk_46EF43E2E354;
      a14 = &unk_46EF43E2E210;
      a15 = sub_46EF3B3C8B10;
      a16 = &unk_46EF43E2E242;
      a17 = &unk_46EF43E2E250;
      a18 = sub_46EF3B3CDDD0;
      a19 = &unk_46EF43E2E242;
      a20 = &unk_46EF43E2E270;
      a21 = sub_46EF3B3CE5B0;
      a22 = &unk_46EF43E2E2C0;
      a23 = &unk_46EF43E2E2D0;
      a24 = sub_46EF3B3CE990;
      a25 = &unk_46EF43E2E242;
      a26 = &unk_46EF43E2E2F0;
      a27 = sub_46EF3B3D0970;
      a28 = &unk_46EF43E2E354;
      a29 = &unk_46EF43E2E360;
      a30 = sub_46EF3B3D0DD0;
      a31 = &unk_46EF43E2E242;
      a32 = &unk_46EF43E2E4C0;
      a33 = sub_46EF3B3D42F0;
      a34 = &unk_46EF43E40780;
      a35 = &unk_46EF43E2E23E;
      a36 = sub_46EF3B3D54A0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v38 + 1720LL))(
                            v38,
                            v37,
                            &v39,
                            11);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v38 + 1824LL))(v38);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v38 + 128LL))(v38);
      }
    }
  }
  return result;
}
