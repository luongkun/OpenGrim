__int64 *__fastcall sub_46EF35C083D0(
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
        void *a36,
        void *a37,
        void *a38,
        __int64 (__fastcall *a39)(),
        void *a40,
        void *a41,
        __int64 (__fastcall *a42)(),
        void *a43,
        void *a44,
        __int64 (__fastcall *a45)(),
        void *a46,
        void *a47,
        __int64 (__fastcall *a48)(),
        void *a49,
        void *a50,
        __int64 (__fastcall *a51)(),
        void *a52,
        void *a53,
        __int64 (__fastcall *a54)(),
        void *a55,
        void *a56,
        __int64 (__fastcall *a57)(),
        void *a58,
        void *a59,
        __int64 (__fastcall *a60)(),
        void *a61,
        void *a62,
        __int64 (__fastcall *a63)(),
        void *a64)
{
  __int64 *result; // rax
  __int64 v65; // rdx
  __int64 v66; // rsi
  void *v67; // [rsp+368h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x628] = 0;
      *(_OWORD *)&STACK[0x638] = 0;
      *(_OWORD *)&STACK[0x648] = 0;
      *(_OWORD *)&STACK[0x658] = 0;
      *(_OWORD *)&STACK[0x668] = 0;
      v67 = &unk_46EF43E2F3A1;
      a5 = &unk_46EF43E2F350;
      a6 = sub_46EF36853850;
      a7 = &unk_46EF43E2F007;
      a8 = &unk_46EF43E342B0;
      a9 = sub_46EF36856E50;
      a10 = &unk_46EF43E2E2C0;
      a11 = &unk_46EF43E2FA91;
      a12 = sub_46EF36858F80;
      a13 = &unk_46EF43E2E56A;
      a14 = &unk_46EF43E2F350;
      a15 = sub_46EF36859080;
      a16 = &unk_46EF43E2EFFB;
      a17 = &unk_46EF43E342C0;
      a18 = sub_46EF36859180;
      a19 = &unk_46EF43E2F342;
      a20 = &unk_46EF43E342D0;
      a21 = sub_46EF36859280;
      a22 = &unk_46EF43E2EF7E;
      a23 = &unk_46EF43E2EF90;
      a24 = sub_46EF36859380;
      a25 = &unk_46EF43E2E562;
      a26 = &unk_46EF43E2EF90;
      a27 = sub_46EF3685EAA0;
      a28 = &unk_46EF43E2EF75;
      a29 = &unk_46EF43E2E713;
      a30 = sub_46EF3685EB00;
      a31 = &unk_46EF43E2EF48;
      a32 = &unk_46EF43E2EF60;
      a33 = sub_46EF36863930;
      a34 = &unk_46EF43E2E227;
      a35 = &unk_46EF43E2E229;
      a36 = &unk_46EF368657B0;
      a37 = &unk_46EF43E2E227;
      a38 = &unk_46EF43E2EC80;
      a39 = sub_46EF368657C0;
      a40 = &unk_46EF43E2E227;
      a41 = &unk_46EF43E2ECA0;
      a42 = sub_46EF368660B0;
      a43 = &unk_46EF43E2E227;
      a44 = &unk_46EF43E2ECC0;
      a45 = sub_46EF36867DB0;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2ECF0;
      a48 = sub_46EF36867E80;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2E4C0;
      a51 = sub_46EF368689C0;
      a52 = &unk_46EF43E2E242;
      a53 = &unk_46EF43E2E591;
      a54 = sub_46EF36869B70;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E597;
      a57 = sub_46EF3686BE40;
      a58 = &unk_46EF43E2E242;
      a59 = &unk_46EF43E2E5A0;
      a60 = sub_46EF3686BF10;
      a61 = &unk_46EF43E2E242;
      a62 = &unk_46EF43E2E4C0;
      a63 = sub_46EF3686CB10;
      a64 = &unk_46EF43E2E227;
      STACK[0x550] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x558] = (unsigned __int64)sub_46EF3686DD80;
      STACK[0x560] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x568] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x570] = (unsigned __int64)sub_46EF3686EC40;
      STACK[0x578] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x580] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x588] = (unsigned __int64)sub_46EF3686FA10;
      STACK[0x590] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x598] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x5A0] = (unsigned __int64)sub_46EF368701F0;
      STACK[0x5A8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x5B0] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x5B8] = (unsigned __int64)sub_46EF36870670;
      STACK[0x5C0] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x5C8] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x5D0] = (unsigned __int64)sub_46EF36870A50;
      STACK[0x5D8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5E0] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x5E8] = (unsigned __int64)sub_46EF36872A30;
      STACK[0x5F0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x5F8] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x600] = (unsigned __int64)sub_46EF368731B0;
      STACK[0x608] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x610] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x618] = (unsigned __int64)sub_46EF36873610;
      STACK[0x620] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x628] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x630] = (unsigned __int64)sub_46EF36876B30;
      STACK[0x638] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x640] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x648] = (unsigned __int64)sub_46EF36878950;
      STACK[0x650] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x658] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x660] = (unsigned __int64)sub_46EF36878FD0;
      STACK[0x668] = (unsigned __int64)&unk_46EF43E342F0;
      STACK[0x670] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x678] = (unsigned __int64)sub_46EF3687A190;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            33);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 1824LL))(v66);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 128LL))(v66);
      }
    }
  }
  return result;
}
