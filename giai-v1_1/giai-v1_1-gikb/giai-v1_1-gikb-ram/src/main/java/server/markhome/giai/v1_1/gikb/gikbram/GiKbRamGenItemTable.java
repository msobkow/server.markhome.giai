
// Description: Java 25 in-memory RAM DbIO implementation for GenItem.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.gikb.gikbram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikb.buff.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/*
 *	GiKbRamGenItemTable in-memory RAM DbIO implementation
 *	for GenItem.
 */
public class GiKbRamGenItemTable
	implements IGiKbGenItemTable
{
	private IGiKbSchema schema;
	private Map< IGiKbGenItemPKey,
				GiKbBuffGenItem > dictByPKey
		= new HashMap< IGiKbGenItemPKey,
				GiKbBuffGenItem >();
	private Map< GiKbBuffGenItemByTenantIdxKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenItem >> dictByTenantIdx
		= new HashMap< GiKbBuffGenItemByTenantIdxKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenItem >>();
	private Map< GiKbBuffGenItemByCartIdxKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenItem >> dictByCartIdx
		= new HashMap< GiKbBuffGenItemByCartIdxKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenItem >>();
	private Map< GiKbBuffGenItemByRuleTypeIdxKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenItem >> dictByRuleTypeIdx
		= new HashMap< GiKbBuffGenItemByRuleTypeIdxKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenItem >>();
	private Map< GiKbBuffGenItemByToolSetIdxKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenItem >> dictByToolSetIdx
		= new HashMap< GiKbBuffGenItemByToolSetIdxKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenItem >>();
	private Map< GiKbBuffGenItemByScopeIdxKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenItem >> dictByScopeIdx
		= new HashMap< GiKbBuffGenItemByScopeIdxKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenItem >>();
	private Map< GiKbBuffGenItemByGenDefIdxKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenItem >> dictByGenDefIdx
		= new HashMap< GiKbBuffGenItemByGenDefIdxKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenItem >>();
	private Map< GiKbBuffGenItemByAltIdxKey,
			GiKbBuffGenItem > dictByAltIdx
		= new HashMap< GiKbBuffGenItemByAltIdxKey,
			GiKbBuffGenItem >();
	private Map< GiKbBuffGenItemByGelExecIdxKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenItem >> dictByGelExecIdx
		= new HashMap< GiKbBuffGenItemByGelExecIdxKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenItem >>();
	private Map< GiKbBuffGenItemByProbeIdxKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenItem >> dictByProbeIdx
		= new HashMap< GiKbBuffGenItemByProbeIdxKey,
				Map< GiKbBuffGenItemPKey,
					GiKbBuffGenItem >>();

	public GiKbRamGenItemTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffGenItem ensureRec(IGiKbGenItem rec) {
		return (((GiKbBuffGenItemFactoryService)(schema.getGiKbBuffFactory().getFactoryGenItem())).ensureRec(rec));
	}

	@Override
	public IGiKbGenItem createGenItem( IGiKbAuthorization Authorization,
		IGiKbGenItem iBuff )
	{
		final String S_ProcName = "createGenItem";
		
		GiKbBuffGenItem Buff = (GiKbBuffGenItem)ensureRec(iBuff);
		GiKbBuffGenItemPKey pkey = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		pkey.setRequiredTenantId(Buff.getRequiredTenantId());
		pkey.setRequiredTenantId(Buff.getRequiredTenantId());
		pkey.setRequiredCartridgeId(Buff.getRequiredCartridgeId());
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredCartridgeId( Buff.getRequiredCartridgeId() );
		pkey.setRequiredItemId( schema.nextGenItemIdGen() );
		Buff.setRequiredOwnerTenant( pkey.getRequiredTenantId() );
		Buff.setRequiredContainerCartridge( pkey.getRequiredTenantId(),
			pkey.getRequiredCartridgeId() );
		Buff.setRequiredTenantId( pkey.getRequiredTenantId() );
		Buff.setRequiredCartridgeId( pkey.getRequiredCartridgeId() );
		Buff.setRequiredItemId( pkey.getRequiredItemId() );
		GiKbBuffGenItemByTenantIdxKey keyTenantIdx = (GiKbBuffGenItemByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		GiKbBuffGenItemByCartIdxKey keyCartIdx = (GiKbBuffGenItemByCartIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByCartIdxKey();
		keyCartIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyCartIdx.setRequiredCartridgeId( Buff.getRequiredCartridgeId() );

		GiKbBuffGenItemByRuleTypeIdxKey keyRuleTypeIdx = (GiKbBuffGenItemByRuleTypeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		keyRuleTypeIdx.setRequiredRuleTypeId( Buff.getRequiredRuleTypeId() );

		GiKbBuffGenItemByToolSetIdxKey keyToolSetIdx = (GiKbBuffGenItemByToolSetIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByToolSetIdxKey();
		keyToolSetIdx.setRequiredToolSetId( Buff.getRequiredToolSetId() );

		GiKbBuffGenItemByScopeIdxKey keyScopeIdx = (GiKbBuffGenItemByScopeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByScopeIdxKey();
		keyScopeIdx.setOptionalScopeDefId( Buff.getOptionalScopeDefId() );

		GiKbBuffGenItemByGenDefIdxKey keyGenDefIdx = (GiKbBuffGenItemByGenDefIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByGenDefIdxKey();
		keyGenDefIdx.setRequiredGenDefId( Buff.getRequiredGenDefId() );

		GiKbBuffGenItemByAltIdxKey keyAltIdx = (GiKbBuffGenItemByAltIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByAltIdxKey();
		keyAltIdx.setRequiredName( Buff.getRequiredName() );
		keyAltIdx.setRequiredToolSetId( Buff.getRequiredToolSetId() );
		keyAltIdx.setOptionalScopeDefId( Buff.getOptionalScopeDefId() );
		keyAltIdx.setRequiredGenDefId( Buff.getRequiredGenDefId() );

		GiKbBuffGenItemByGelExecIdxKey keyGelExecIdx = (GiKbBuffGenItemByGelExecIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByGelExecIdxKey();
		keyGelExecIdx.setOptionalGelExecutableTenantId( Buff.getOptionalGelExecutableTenantId() );
		keyGelExecIdx.setOptionalGelExecutableGelCacheId( Buff.getOptionalGelExecutableGelCacheId() );
		keyGelExecIdx.setOptionalGelExecutableId( Buff.getOptionalGelExecutableId() );

		GiKbBuffGenItemByProbeIdxKey keyProbeIdx = (GiKbBuffGenItemByProbeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByProbeIdxKey();
		keyProbeIdx.setOptionalProbeTenantId( Buff.getOptionalProbeTenantId() );
		keyProbeIdx.setOptionalProbeCartridgeId( Buff.getOptionalProbeCartridgeId() );
		keyProbeIdx.setOptionalProbeGenItemId( Buff.getOptionalProbeGenItemId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByAltIdx.containsKey( keyAltIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"GenItemAlt",
				"GenItemAlt",
				keyAltIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Owner",
						"Owner",
						"Tenant",
						"Tenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableRuleCart().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredCartridgeId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"Cartridge",
						"Cartridge",
						"RuleCart",
						"RuleCart",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableRuleType().readDerivedByIdIdx( Authorization,
						Buff.getRequiredRuleTypeId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Lookup",
						"Lookup",
						"RuleType",
						"RuleType",
						"RuleType",
						"RuleType",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableToolSet().readDerivedByIdIdx( Authorization,
						Buff.getRequiredToolSetId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Lookup",
						"Lookup",
						"ToolSet",
						"ToolSet",
						"ToolSet",
						"ToolSet",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableDefClass().readDerivedByIdIdx( Authorization,
						Buff.getRequiredGenDefId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Lookup",
						"Lookup",
						"GenDef",
						"GenDef",
						"DefClass",
						"DefClass",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictTenantIdx;
		if( dictByTenantIdx.containsKey( keyTenantIdx ) ) {
			subdictTenantIdx = dictByTenantIdx.get( keyTenantIdx );
		}
		else {
			subdictTenantIdx = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByTenantIdx.put( keyTenantIdx, subdictTenantIdx );
		}
		subdictTenantIdx.put( pkey, Buff );

		Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictCartIdx;
		if( dictByCartIdx.containsKey( keyCartIdx ) ) {
			subdictCartIdx = dictByCartIdx.get( keyCartIdx );
		}
		else {
			subdictCartIdx = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByCartIdx.put( keyCartIdx, subdictCartIdx );
		}
		subdictCartIdx.put( pkey, Buff );

		Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictRuleTypeIdx;
		if( dictByRuleTypeIdx.containsKey( keyRuleTypeIdx ) ) {
			subdictRuleTypeIdx = dictByRuleTypeIdx.get( keyRuleTypeIdx );
		}
		else {
			subdictRuleTypeIdx = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByRuleTypeIdx.put( keyRuleTypeIdx, subdictRuleTypeIdx );
		}
		subdictRuleTypeIdx.put( pkey, Buff );

		Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictToolSetIdx;
		if( dictByToolSetIdx.containsKey( keyToolSetIdx ) ) {
			subdictToolSetIdx = dictByToolSetIdx.get( keyToolSetIdx );
		}
		else {
			subdictToolSetIdx = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByToolSetIdx.put( keyToolSetIdx, subdictToolSetIdx );
		}
		subdictToolSetIdx.put( pkey, Buff );

		Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictScopeIdx;
		if( dictByScopeIdx.containsKey( keyScopeIdx ) ) {
			subdictScopeIdx = dictByScopeIdx.get( keyScopeIdx );
		}
		else {
			subdictScopeIdx = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByScopeIdx.put( keyScopeIdx, subdictScopeIdx );
		}
		subdictScopeIdx.put( pkey, Buff );

		Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictGenDefIdx;
		if( dictByGenDefIdx.containsKey( keyGenDefIdx ) ) {
			subdictGenDefIdx = dictByGenDefIdx.get( keyGenDefIdx );
		}
		else {
			subdictGenDefIdx = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByGenDefIdx.put( keyGenDefIdx, subdictGenDefIdx );
		}
		subdictGenDefIdx.put( pkey, Buff );

		dictByAltIdx.put( keyAltIdx, Buff );

		Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictGelExecIdx;
		if( dictByGelExecIdx.containsKey( keyGelExecIdx ) ) {
			subdictGelExecIdx = dictByGelExecIdx.get( keyGelExecIdx );
		}
		else {
			subdictGelExecIdx = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByGelExecIdx.put( keyGelExecIdx, subdictGelExecIdx );
		}
		subdictGelExecIdx.put( pkey, Buff );

		Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictProbeIdx;
		if( dictByProbeIdx.containsKey( keyProbeIdx ) ) {
			subdictProbeIdx = dictByProbeIdx.get( keyProbeIdx );
		}
		else {
			subdictProbeIdx = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByProbeIdx.put( keyProbeIdx, subdictProbeIdx );
		}
		subdictProbeIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbGenItem.CLASS_CODE) {
				GiKbBuffGenItem retbuff = ((GiKbBuffGenItem)(schema.getGiKbBuffFactory().getFactoryGenItem().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGenIterator.CLASS_CODE) {
				GiKbBuffGenIterator retbuff = ((GiKbBuffGenIterator)(schema.getGiKbBuffFactory().getFactoryGenIterator().newRec()));
				retbuff.set((IGiKbGenIterator)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGenReference.CLASS_CODE) {
				GiKbBuffGenReference retbuff = ((GiKbBuffGenReference)(schema.getGiKbBuffFactory().getFactoryGenReference().newRec()));
				retbuff.set((IGiKbGenReference)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGenRule.CLASS_CODE) {
				GiKbBuffGenRule retbuff = ((GiKbBuffGenRule)(schema.getGiKbBuffFactory().getFactoryGenRule().newRec()));
				retbuff.set((IGiKbGenRule)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGenTrunc.CLASS_CODE) {
				GiKbBuffGenTrunc retbuff = ((GiKbBuffGenTrunc)(schema.getGiKbBuffFactory().getFactoryGenTrunc().newRec()));
				retbuff.set((IGiKbGenTrunc)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGenFile.CLASS_CODE) {
				GiKbBuffGenFile retbuff = ((GiKbBuffGenFile)(schema.getGiKbBuffFactory().getFactoryGenFile().newRec()));
				retbuff.set((IGiKbGenFile)Buff);
				return( retbuff );
			}
			else if (classCode == IGiKbGenBind.CLASS_CODE) {
				GiKbBuffGenBind retbuff = ((GiKbBuffGenBind)(schema.getGiKbBuffFactory().getFactoryGenBind().newRec()));
				retbuff.set((IGiKbGenBind)Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbGenItem readDerived( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		{	$implCommaIJavaOptAtomType$ testTenantId = TenantId;
			if (testTenantId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testCartridgeId = CartridgeId;
			if (testCartridgeId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testItemId = ItemId;
			if (testItemId == null) {
				return( null );
			}
		}
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		key.setRequiredItemId( ItemId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbGenItem readDerived( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerived";
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredCartridgeId( PKey.getRequiredCartridgeId() );
		key.setRequiredItemId( PKey.getRequiredItemId() );
		IGiKbGenItem buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenItem lockDerived( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "GiKbRamGenItem.lockDerived";
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredCartridgeId( PKey.getRequiredCartridgeId() );
		key.setRequiredItemId( PKey.getRequiredItemId() );
		IGiKbGenItem buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenItem[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamGenItem.readAllDerived";
		IGiKbGenItem[] retList = new IGiKbGenItem[ dictByPKey.values().size() ];
		Iterator< GiKbBuffGenItem > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbGenItem[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByTenantIdx";
		GiKbBuffGenItemByTenantIdxKey key = (GiKbBuffGenItemByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByTenantIdxKey();

		key.setRequiredTenantId( TenantId );
		IGiKbGenItem[] recArray;
		if( dictByTenantIdx.containsKey( key ) ) {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictTenantIdx
				= dictByTenantIdx.get( key );
			recArray = new IGiKbGenItem[ subdictTenantIdx.size() ];
			Iterator< GiKbBuffGenItem > iter = subdictTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictTenantIdx
				= new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByTenantIdx.put( key, subdictTenantIdx );
			recArray = new IGiKbGenItem[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGenItem[] readDerivedByCartIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByCartIdx";
		GiKbBuffGenItemByCartIdxKey key = (GiKbBuffGenItemByCartIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByCartIdxKey();

		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		IGiKbGenItem[] recArray;
		if( dictByCartIdx.containsKey( key ) ) {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictCartIdx
				= dictByCartIdx.get( key );
			recArray = new IGiKbGenItem[ subdictCartIdx.size() ];
			Iterator< GiKbBuffGenItem > iter = subdictCartIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictCartIdx
				= new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByCartIdx.put( key, subdictCartIdx );
			recArray = new IGiKbGenItem[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGenItem[] readDerivedByRuleTypeIdx( IGiKbAuthorization Authorization,
		short RuleTypeId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByRuleTypeIdx";
		GiKbBuffGenItemByRuleTypeIdxKey key = (GiKbBuffGenItemByRuleTypeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByRuleTypeIdxKey();

		key.setRequiredRuleTypeId( RuleTypeId );
		IGiKbGenItem[] recArray;
		if( dictByRuleTypeIdx.containsKey( key ) ) {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictRuleTypeIdx
				= dictByRuleTypeIdx.get( key );
			recArray = new IGiKbGenItem[ subdictRuleTypeIdx.size() ];
			Iterator< GiKbBuffGenItem > iter = subdictRuleTypeIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictRuleTypeIdx
				= new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByRuleTypeIdx.put( key, subdictRuleTypeIdx );
			recArray = new IGiKbGenItem[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGenItem[] readDerivedByToolSetIdx( IGiKbAuthorization Authorization,
		short ToolSetId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByToolSetIdx";
		GiKbBuffGenItemByToolSetIdxKey key = (GiKbBuffGenItemByToolSetIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByToolSetIdxKey();

		key.setRequiredToolSetId( ToolSetId );
		IGiKbGenItem[] recArray;
		if( dictByToolSetIdx.containsKey( key ) ) {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictToolSetIdx
				= dictByToolSetIdx.get( key );
			recArray = new IGiKbGenItem[ subdictToolSetIdx.size() ];
			Iterator< GiKbBuffGenItem > iter = subdictToolSetIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictToolSetIdx
				= new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByToolSetIdx.put( key, subdictToolSetIdx );
			recArray = new IGiKbGenItem[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGenItem[] readDerivedByScopeIdx( IGiKbAuthorization Authorization,
		Short ScopeDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByScopeIdx";
		GiKbBuffGenItemByScopeIdxKey key = (GiKbBuffGenItemByScopeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByScopeIdxKey();

		key.setOptionalScopeDefId( ScopeDefId );
		IGiKbGenItem[] recArray;
		if( dictByScopeIdx.containsKey( key ) ) {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictScopeIdx
				= dictByScopeIdx.get( key );
			recArray = new IGiKbGenItem[ subdictScopeIdx.size() ];
			Iterator< GiKbBuffGenItem > iter = subdictScopeIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictScopeIdx
				= new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByScopeIdx.put( key, subdictScopeIdx );
			recArray = new IGiKbGenItem[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGenItem[] readDerivedByGenDefIdx( IGiKbAuthorization Authorization,
		short GenDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByGenDefIdx";
		GiKbBuffGenItemByGenDefIdxKey key = (GiKbBuffGenItemByGenDefIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByGenDefIdxKey();

		key.setRequiredGenDefId( GenDefId );
		IGiKbGenItem[] recArray;
		if( dictByGenDefIdx.containsKey( key ) ) {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictGenDefIdx
				= dictByGenDefIdx.get( key );
			recArray = new IGiKbGenItem[ subdictGenDefIdx.size() ];
			Iterator< GiKbBuffGenItem > iter = subdictGenDefIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictGenDefIdx
				= new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByGenDefIdx.put( key, subdictGenDefIdx );
			recArray = new IGiKbGenItem[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGenItem readDerivedByAltIdx( IGiKbAuthorization Authorization,
		String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByAltIdx";
		GiKbBuffGenItemByAltIdxKey key = (GiKbBuffGenItemByAltIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByAltIdxKey();

		key.setRequiredName( Name );
		key.setRequiredToolSetId( ToolSetId );
		key.setOptionalScopeDefId( ScopeDefId );
		key.setRequiredGenDefId( GenDefId );
		IGiKbGenItem buff;
		if( dictByAltIdx.containsKey( key ) ) {
			buff = dictByAltIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenItem[] readDerivedByGelExecIdx( IGiKbAuthorization Authorization,
		Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByGelExecIdx";
		GiKbBuffGenItemByGelExecIdxKey key = (GiKbBuffGenItemByGelExecIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByGelExecIdxKey();

		key.setOptionalGelExecutableTenantId( GelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( GelExecutableGelCacheId );
		key.setOptionalGelExecutableId( GelExecutableId );
		IGiKbGenItem[] recArray;
		if( dictByGelExecIdx.containsKey( key ) ) {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictGelExecIdx
				= dictByGelExecIdx.get( key );
			recArray = new IGiKbGenItem[ subdictGelExecIdx.size() ];
			Iterator< GiKbBuffGenItem > iter = subdictGelExecIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictGelExecIdx
				= new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByGelExecIdx.put( key, subdictGelExecIdx );
			recArray = new IGiKbGenItem[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGenItem[] readDerivedByProbeIdx( IGiKbAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByProbeIdx";
		GiKbBuffGenItemByProbeIdxKey key = (GiKbBuffGenItemByProbeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByProbeIdxKey();

		key.setOptionalProbeTenantId( ProbeTenantId );
		key.setOptionalProbeCartridgeId( ProbeCartridgeId );
		key.setOptionalProbeGenItemId( ProbeGenItemId );
		IGiKbGenItem[] recArray;
		if( dictByProbeIdx.containsKey( key ) ) {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictProbeIdx
				= dictByProbeIdx.get( key );
			recArray = new IGiKbGenItem[ subdictProbeIdx.size() ];
			Iterator< GiKbBuffGenItem > iter = subdictProbeIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdictProbeIdx
				= new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByProbeIdx.put( key, subdictProbeIdx );
			recArray = new IGiKbGenItem[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGenItem readDerivedByItemIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		final String S_ProcName = "GiKbRamGenItem.readDerivedByItemIdIdx() ";
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		key.setRequiredItemId( ItemId );
		IGiKbGenItem buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenItem readRec( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		key.setRequiredItemId( ItemId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbGenItem readRec( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "GiKbRamGenItem.readRec";
		IGiKbGenItem buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGenItem.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenItem lockRec( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbGenItem buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGenItem.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGenItem[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamGenItem.readAllRec";
		IGiKbGenItem buff;
		ArrayList<IGiKbGenItem> filteredList = new ArrayList<IGiKbGenItem>();
		IGiKbGenItem[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenItem[0] ) );
	}

	@Override
	public IGiKbGenItem readRecByItemIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByItemIdIdx() ";
		IGiKbGenItem buff = readDerivedByItemIdIdx( Authorization,
			TenantId,
			CartridgeId,
			ItemId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
			return( (IGiKbGenItem)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGenItem[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByTenantIdx() ";
		IGiKbGenItem buff;
		ArrayList<IGiKbGenItem> filteredList = new ArrayList<IGiKbGenItem>();
		IGiKbGenItem[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenItem)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenItem[0] ) );
	}

	@Override
	public IGiKbGenItem[] readRecByCartIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByCartIdx() ";
		IGiKbGenItem buff;
		ArrayList<IGiKbGenItem> filteredList = new ArrayList<IGiKbGenItem>();
		IGiKbGenItem[] buffList = readDerivedByCartIdx( Authorization,
			TenantId,
			CartridgeId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenItem)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenItem[0] ) );
	}

	@Override
	public IGiKbGenItem[] readRecByRuleTypeIdx( IGiKbAuthorization Authorization,
		short RuleTypeId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByRuleTypeIdx() ";
		IGiKbGenItem buff;
		ArrayList<IGiKbGenItem> filteredList = new ArrayList<IGiKbGenItem>();
		IGiKbGenItem[] buffList = readDerivedByRuleTypeIdx( Authorization,
			RuleTypeId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenItem)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenItem[0] ) );
	}

	@Override
	public IGiKbGenItem[] readRecByToolSetIdx( IGiKbAuthorization Authorization,
		short ToolSetId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByToolSetIdx() ";
		IGiKbGenItem buff;
		ArrayList<IGiKbGenItem> filteredList = new ArrayList<IGiKbGenItem>();
		IGiKbGenItem[] buffList = readDerivedByToolSetIdx( Authorization,
			ToolSetId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenItem)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenItem[0] ) );
	}

	@Override
	public IGiKbGenItem[] readRecByScopeIdx( IGiKbAuthorization Authorization,
		Short ScopeDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByScopeIdx() ";
		IGiKbGenItem buff;
		ArrayList<IGiKbGenItem> filteredList = new ArrayList<IGiKbGenItem>();
		IGiKbGenItem[] buffList = readDerivedByScopeIdx( Authorization,
			ScopeDefId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenItem)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenItem[0] ) );
	}

	@Override
	public IGiKbGenItem[] readRecByGenDefIdx( IGiKbAuthorization Authorization,
		short GenDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByGenDefIdx() ";
		IGiKbGenItem buff;
		ArrayList<IGiKbGenItem> filteredList = new ArrayList<IGiKbGenItem>();
		IGiKbGenItem[] buffList = readDerivedByGenDefIdx( Authorization,
			GenDefId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenItem)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenItem[0] ) );
	}

	@Override
	public IGiKbGenItem readRecByAltIdx( IGiKbAuthorization Authorization,
		String Name,
		short ToolSetId,
		Short ScopeDefId,
		short GenDefId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByAltIdx() ";
		IGiKbGenItem buff = readDerivedByAltIdx( Authorization,
			Name,
			ToolSetId,
			ScopeDefId,
			GenDefId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
			return( (IGiKbGenItem)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGenItem[] readRecByGelExecIdx( IGiKbAuthorization Authorization,
		Long GelExecutableTenantId,
		Long GelExecutableGelCacheId,
		Long GelExecutableId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByGelExecIdx() ";
		IGiKbGenItem buff;
		ArrayList<IGiKbGenItem> filteredList = new ArrayList<IGiKbGenItem>();
		IGiKbGenItem[] buffList = readDerivedByGelExecIdx( Authorization,
			GelExecutableTenantId,
			GelExecutableGelCacheId,
			GelExecutableId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenItem)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenItem[0] ) );
	}

	@Override
	public IGiKbGenItem[] readRecByProbeIdx( IGiKbAuthorization Authorization,
		Long ProbeTenantId,
		Long ProbeCartridgeId,
		Long ProbeGenItemId )
	{
		final String S_ProcName = "GiKbRamGenItem.readRecByProbeIdx() ";
		IGiKbGenItem buff;
		ArrayList<IGiKbGenItem> filteredList = new ArrayList<IGiKbGenItem>();
		IGiKbGenItem[] buffList = readDerivedByProbeIdx( Authorization,
			ProbeTenantId,
			ProbeCartridgeId,
			ProbeGenItemId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGenItem.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGenItem)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGenItem[0] ) );
	}

	@Override
	public IGiKbGenItem updateGenItem( IGiKbAuthorization Authorization,
		IGiKbGenItem iBuff )
	{
		GiKbBuffGenItem Buff = (GiKbBuffGenItem)ensureRec(iBuff);
		GiKbBuffGenItemPKey pkey = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		pkey = (GiKbBuffGenItemPKey)Buff.getPKey();
		GiKbBuffGenItem existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateGenItem",
				"Existing record not found",
				"Existing record not found",
				"GenItem",
				"GenItem",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateGenItem",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffGenItemByTenantIdxKey existingKeyTenantIdx = (GiKbBuffGenItemByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByTenantIdxKey();
		existingKeyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		GiKbBuffGenItemByTenantIdxKey newKeyTenantIdx = (GiKbBuffGenItemByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByTenantIdxKey();
		newKeyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		GiKbBuffGenItemByCartIdxKey existingKeyCartIdx = (GiKbBuffGenItemByCartIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByCartIdxKey();
		existingKeyCartIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyCartIdx.setRequiredCartridgeId( existing.getRequiredCartridgeId() );

		GiKbBuffGenItemByCartIdxKey newKeyCartIdx = (GiKbBuffGenItemByCartIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByCartIdxKey();
		newKeyCartIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyCartIdx.setRequiredCartridgeId( Buff.getRequiredCartridgeId() );

		GiKbBuffGenItemByRuleTypeIdxKey existingKeyRuleTypeIdx = (GiKbBuffGenItemByRuleTypeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		existingKeyRuleTypeIdx.setRequiredRuleTypeId( existing.getRequiredRuleTypeId() );

		GiKbBuffGenItemByRuleTypeIdxKey newKeyRuleTypeIdx = (GiKbBuffGenItemByRuleTypeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		newKeyRuleTypeIdx.setRequiredRuleTypeId( Buff.getRequiredRuleTypeId() );

		GiKbBuffGenItemByToolSetIdxKey existingKeyToolSetIdx = (GiKbBuffGenItemByToolSetIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByToolSetIdxKey();
		existingKeyToolSetIdx.setRequiredToolSetId( existing.getRequiredToolSetId() );

		GiKbBuffGenItemByToolSetIdxKey newKeyToolSetIdx = (GiKbBuffGenItemByToolSetIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByToolSetIdxKey();
		newKeyToolSetIdx.setRequiredToolSetId( Buff.getRequiredToolSetId() );

		GiKbBuffGenItemByScopeIdxKey existingKeyScopeIdx = (GiKbBuffGenItemByScopeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByScopeIdxKey();
		existingKeyScopeIdx.setOptionalScopeDefId( existing.getOptionalScopeDefId() );

		GiKbBuffGenItemByScopeIdxKey newKeyScopeIdx = (GiKbBuffGenItemByScopeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByScopeIdxKey();
		newKeyScopeIdx.setOptionalScopeDefId( Buff.getOptionalScopeDefId() );

		GiKbBuffGenItemByGenDefIdxKey existingKeyGenDefIdx = (GiKbBuffGenItemByGenDefIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByGenDefIdxKey();
		existingKeyGenDefIdx.setRequiredGenDefId( existing.getRequiredGenDefId() );

		GiKbBuffGenItemByGenDefIdxKey newKeyGenDefIdx = (GiKbBuffGenItemByGenDefIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByGenDefIdxKey();
		newKeyGenDefIdx.setRequiredGenDefId( Buff.getRequiredGenDefId() );

		GiKbBuffGenItemByAltIdxKey existingKeyAltIdx = (GiKbBuffGenItemByAltIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByAltIdxKey();
		existingKeyAltIdx.setRequiredName( existing.getRequiredName() );
		existingKeyAltIdx.setRequiredToolSetId( existing.getRequiredToolSetId() );
		existingKeyAltIdx.setOptionalScopeDefId( existing.getOptionalScopeDefId() );
		existingKeyAltIdx.setRequiredGenDefId( existing.getRequiredGenDefId() );

		GiKbBuffGenItemByAltIdxKey newKeyAltIdx = (GiKbBuffGenItemByAltIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByAltIdxKey();
		newKeyAltIdx.setRequiredName( Buff.getRequiredName() );
		newKeyAltIdx.setRequiredToolSetId( Buff.getRequiredToolSetId() );
		newKeyAltIdx.setOptionalScopeDefId( Buff.getOptionalScopeDefId() );
		newKeyAltIdx.setRequiredGenDefId( Buff.getRequiredGenDefId() );

		GiKbBuffGenItemByGelExecIdxKey existingKeyGelExecIdx = (GiKbBuffGenItemByGelExecIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByGelExecIdxKey();
		existingKeyGelExecIdx.setOptionalGelExecutableTenantId( existing.getOptionalGelExecutableTenantId() );
		existingKeyGelExecIdx.setOptionalGelExecutableGelCacheId( existing.getOptionalGelExecutableGelCacheId() );
		existingKeyGelExecIdx.setOptionalGelExecutableId( existing.getOptionalGelExecutableId() );

		GiKbBuffGenItemByGelExecIdxKey newKeyGelExecIdx = (GiKbBuffGenItemByGelExecIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByGelExecIdxKey();
		newKeyGelExecIdx.setOptionalGelExecutableTenantId( Buff.getOptionalGelExecutableTenantId() );
		newKeyGelExecIdx.setOptionalGelExecutableGelCacheId( Buff.getOptionalGelExecutableGelCacheId() );
		newKeyGelExecIdx.setOptionalGelExecutableId( Buff.getOptionalGelExecutableId() );

		GiKbBuffGenItemByProbeIdxKey existingKeyProbeIdx = (GiKbBuffGenItemByProbeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByProbeIdxKey();
		existingKeyProbeIdx.setOptionalProbeTenantId( existing.getOptionalProbeTenantId() );
		existingKeyProbeIdx.setOptionalProbeCartridgeId( existing.getOptionalProbeCartridgeId() );
		existingKeyProbeIdx.setOptionalProbeGenItemId( existing.getOptionalProbeGenItemId() );

		GiKbBuffGenItemByProbeIdxKey newKeyProbeIdx = (GiKbBuffGenItemByProbeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByProbeIdxKey();
		newKeyProbeIdx.setOptionalProbeTenantId( Buff.getOptionalProbeTenantId() );
		newKeyProbeIdx.setOptionalProbeCartridgeId( Buff.getOptionalProbeCartridgeId() );
		newKeyProbeIdx.setOptionalProbeGenItemId( Buff.getOptionalProbeGenItemId() );

		// Check unique indexes

		if( ! existingKeyAltIdx.equals( newKeyAltIdx ) ) {
			if( dictByAltIdx.containsKey( newKeyAltIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateGenItem",
					"GenItemAlt",
					"GenItemAlt",
					newKeyAltIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateGenItem",
						"Owner",
						"Owner",
						"Tenant",
						"Tenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableRuleCart().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredCartridgeId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateGenItem",
						"Container",
						"Container",
						"Cartridge",
						"Cartridge",
						"RuleCart",
						"RuleCart",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableRuleType().readDerivedByIdIdx( Authorization,
						Buff.getRequiredRuleTypeId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateGenItem",
						"Lookup",
						"Lookup",
						"RuleType",
						"RuleType",
						"RuleType",
						"RuleType",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableToolSet().readDerivedByIdIdx( Authorization,
						Buff.getRequiredToolSetId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateGenItem",
						"Lookup",
						"Lookup",
						"ToolSet",
						"ToolSet",
						"ToolSet",
						"ToolSet",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableDefClass().readDerivedByIdIdx( Authorization,
						Buff.getRequiredGenDefId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateGenItem",
						"Lookup",
						"Lookup",
						"GenDef",
						"GenDef",
						"DefClass",
						"DefClass",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByTenantIdx.get( existingKeyTenantIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTenantIdx.containsKey( newKeyTenantIdx ) ) {
			subdict = dictByTenantIdx.get( newKeyTenantIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByTenantIdx.put( newKeyTenantIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByCartIdx.get( existingKeyCartIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByCartIdx.containsKey( newKeyCartIdx ) ) {
			subdict = dictByCartIdx.get( newKeyCartIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByCartIdx.put( newKeyCartIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByRuleTypeIdx.get( existingKeyRuleTypeIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByRuleTypeIdx.containsKey( newKeyRuleTypeIdx ) ) {
			subdict = dictByRuleTypeIdx.get( newKeyRuleTypeIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByRuleTypeIdx.put( newKeyRuleTypeIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByToolSetIdx.get( existingKeyToolSetIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByToolSetIdx.containsKey( newKeyToolSetIdx ) ) {
			subdict = dictByToolSetIdx.get( newKeyToolSetIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByToolSetIdx.put( newKeyToolSetIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByScopeIdx.get( existingKeyScopeIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByScopeIdx.containsKey( newKeyScopeIdx ) ) {
			subdict = dictByScopeIdx.get( newKeyScopeIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByScopeIdx.put( newKeyScopeIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByGenDefIdx.get( existingKeyGenDefIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByGenDefIdx.containsKey( newKeyGenDefIdx ) ) {
			subdict = dictByGenDefIdx.get( newKeyGenDefIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByGenDefIdx.put( newKeyGenDefIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByAltIdx.remove( existingKeyAltIdx );
		dictByAltIdx.put( newKeyAltIdx, Buff );

		subdict = dictByGelExecIdx.get( existingKeyGelExecIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByGelExecIdx.containsKey( newKeyGelExecIdx ) ) {
			subdict = dictByGelExecIdx.get( newKeyGelExecIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByGelExecIdx.put( newKeyGelExecIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByProbeIdx.get( existingKeyProbeIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByProbeIdx.containsKey( newKeyProbeIdx ) ) {
			subdict = dictByProbeIdx.get( newKeyProbeIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGenItemPKey, GiKbBuffGenItem >();
			dictByProbeIdx.put( newKeyProbeIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteGenItem( IGiKbAuthorization Authorization,
		IGiKbGenItem iBuff )
	{
		final String S_ProcName = "GiKbRamGenItemTable.deleteGenItem() ";
		GiKbBuffGenItem Buff = (GiKbBuffGenItem)ensureRec(iBuff);
		int classCode;
		GiKbBuffGenItemPKey pkey = (GiKbBuffGenItemPKey)(Buff.getPKey());
		GiKbBuffGenItem existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteGenItem",
				pkey );
		}
					schema.getTableGelExecutable().deleteGelExecutableByPIdx( Authorization,
						existing.getOptionalGelExecutableTenantId(),
						existing.getOptionalGelExecutableGelCacheId(),
						existing.getOptionalGelExecutableId() );
		GiKbBuffGenItemByTenantIdxKey keyTenantIdx = (GiKbBuffGenItemByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		GiKbBuffGenItemByCartIdxKey keyCartIdx = (GiKbBuffGenItemByCartIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByCartIdxKey();
		keyCartIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyCartIdx.setRequiredCartridgeId( existing.getRequiredCartridgeId() );

		GiKbBuffGenItemByRuleTypeIdxKey keyRuleTypeIdx = (GiKbBuffGenItemByRuleTypeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		keyRuleTypeIdx.setRequiredRuleTypeId( existing.getRequiredRuleTypeId() );

		GiKbBuffGenItemByToolSetIdxKey keyToolSetIdx = (GiKbBuffGenItemByToolSetIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByToolSetIdxKey();
		keyToolSetIdx.setRequiredToolSetId( existing.getRequiredToolSetId() );

		GiKbBuffGenItemByScopeIdxKey keyScopeIdx = (GiKbBuffGenItemByScopeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByScopeIdxKey();
		keyScopeIdx.setOptionalScopeDefId( existing.getOptionalScopeDefId() );

		GiKbBuffGenItemByGenDefIdxKey keyGenDefIdx = (GiKbBuffGenItemByGenDefIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByGenDefIdxKey();
		keyGenDefIdx.setRequiredGenDefId( existing.getRequiredGenDefId() );

		GiKbBuffGenItemByAltIdxKey keyAltIdx = (GiKbBuffGenItemByAltIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByAltIdxKey();
		keyAltIdx.setRequiredName( existing.getRequiredName() );
		keyAltIdx.setRequiredToolSetId( existing.getRequiredToolSetId() );
		keyAltIdx.setOptionalScopeDefId( existing.getOptionalScopeDefId() );
		keyAltIdx.setRequiredGenDefId( existing.getRequiredGenDefId() );

		GiKbBuffGenItemByGelExecIdxKey keyGelExecIdx = (GiKbBuffGenItemByGelExecIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByGelExecIdxKey();
		keyGelExecIdx.setOptionalGelExecutableTenantId( existing.getOptionalGelExecutableTenantId() );
		keyGelExecIdx.setOptionalGelExecutableGelCacheId( existing.getOptionalGelExecutableGelCacheId() );
		keyGelExecIdx.setOptionalGelExecutableId( existing.getOptionalGelExecutableId() );

		GiKbBuffGenItemByProbeIdxKey keyProbeIdx = (GiKbBuffGenItemByProbeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByProbeIdxKey();
		keyProbeIdx.setOptionalProbeTenantId( existing.getOptionalProbeTenantId() );
		keyProbeIdx.setOptionalProbeCartridgeId( existing.getOptionalProbeCartridgeId() );
		keyProbeIdx.setOptionalProbeGenItemId( existing.getOptionalProbeGenItemId() );

		// Validate reverse foreign keys

		if( schema.getTableGenIterator().readDerivedByItemIdIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredCartridgeId(),
					existing.getRequiredItemId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGenItem",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GenIterator",
				"GenIterator",
				pkey );
		}

		if( schema.getTableGenReference().readDerivedByItemIdIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredCartridgeId(),
					existing.getRequiredItemId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGenItem",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GenReference",
				"GenReference",
				pkey );
		}

		if( schema.getTableGenRule().readDerivedByItemIdIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredCartridgeId(),
					existing.getRequiredItemId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGenItem",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GenRule",
				"GenRule",
				pkey );
		}

		if( schema.getTableGenBind().readDerivedByItemIdIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredCartridgeId(),
					existing.getRequiredItemId() ) != null )
		{
			throw new CFDependentsDetectedException( getClass(),
				"deleteGenItem",
				"Superclass",
				"Superclass",
				"SuperClass",
				"SuperClass",
				"GenBind",
				"GenBind",
				pkey );
		}

		// Delete is valid
		Map< GiKbBuffGenItemPKey, GiKbBuffGenItem > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTenantIdx.get( keyTenantIdx );
		subdict.remove( pkey );

		subdict = dictByCartIdx.get( keyCartIdx );
		subdict.remove( pkey );

		subdict = dictByRuleTypeIdx.get( keyRuleTypeIdx );
		subdict.remove( pkey );

		subdict = dictByToolSetIdx.get( keyToolSetIdx );
		subdict.remove( pkey );

		subdict = dictByScopeIdx.get( keyScopeIdx );
		subdict.remove( pkey );

		subdict = dictByGenDefIdx.get( keyGenDefIdx );
		subdict.remove( pkey );

		dictByAltIdx.remove( keyAltIdx );

		subdict = dictByGelExecIdx.get( keyGelExecIdx );
		subdict.remove( pkey );

		subdict = dictByProbeIdx.get( keyProbeIdx );
		subdict.remove( pkey );

	}
	@Override
	public void deleteGenItemByItemIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long CartridgeId,
		long ItemId )
	{
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredCartridgeId( CartridgeId );
		key.setRequiredItemId( ItemId );
		deleteGenItemByItemIdIdx( Authorization, key );
	}

	@Override
	public void deleteGenItemByItemIdIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemPKey PKey )
	{
		final String S_ProcName = "deleteGenItemByItemIdIdx";
		GiKbBuffGenItemPKey key = (GiKbBuffGenItemPKey)(schema.getGiKbBuffFactory().getFactoryGenItem().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredCartridgeId( PKey.getRequiredCartridgeId() );
		key.setRequiredItemId( PKey.getRequiredItemId() );
		GiKbBuffGenItemPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffGenItem cur;
		LinkedList<GiKbBuffGenItem> matchSet = new LinkedList<GiKbBuffGenItem>();
		Iterator<GiKbBuffGenItem> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenItem> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenItem)(schema.getTableGenItem().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenItem.CLASS_CODE == subClassCode ) {
				schema.getTableGenItem().deleteGenItem( Authorization, cur );
			}
			else if( IGiKbGenIterator.CLASS_CODE == subClassCode ) {
				schema.getTableGenIterator().deleteGenIterator( Authorization, (IGiKbGenIterator)cur );
			}
			else if( IGiKbGenReference.CLASS_CODE == subClassCode ) {
				schema.getTableGenReference().deleteGenReference( Authorization, (IGiKbGenReference)cur );
			}
			else if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, (IGiKbGenRule)cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else if( IGiKbGenBind.CLASS_CODE == subClassCode ) {
				schema.getTableGenBind().deleteGenBind( Authorization, (IGiKbGenBind)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGenItemByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		GiKbBuffGenItemByTenantIdxKey key = (GiKbBuffGenItemByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteGenItemByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteGenItemByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByTenantIdxKey argKey )
	{
		final String S_ProcName = "deleteGenItemByTenantIdx";
		GiKbBuffGenItem cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenItem> matchSet = new LinkedList<GiKbBuffGenItem>();
		Iterator<GiKbBuffGenItem> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenItem> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenItem)(schema.getTableGenItem().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenItem.CLASS_CODE == subClassCode ) {
				schema.getTableGenItem().deleteGenItem( Authorization, cur );
			}
			else if( IGiKbGenIterator.CLASS_CODE == subClassCode ) {
				schema.getTableGenIterator().deleteGenIterator( Authorization, (IGiKbGenIterator)cur );
			}
			else if( IGiKbGenReference.CLASS_CODE == subClassCode ) {
				schema.getTableGenReference().deleteGenReference( Authorization, (IGiKbGenReference)cur );
			}
			else if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, (IGiKbGenRule)cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else if( IGiKbGenBind.CLASS_CODE == subClassCode ) {
				schema.getTableGenBind().deleteGenBind( Authorization, (IGiKbGenBind)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGenItemByCartIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argCartridgeId )
	{
		GiKbBuffGenItemByCartIdxKey key = (GiKbBuffGenItemByCartIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByCartIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredCartridgeId( argCartridgeId );
		deleteGenItemByCartIdx( Authorization, key );
	}

	@Override
	public void deleteGenItemByCartIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByCartIdxKey argKey )
	{
		final String S_ProcName = "deleteGenItemByCartIdx";
		GiKbBuffGenItem cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenItem> matchSet = new LinkedList<GiKbBuffGenItem>();
		Iterator<GiKbBuffGenItem> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenItem> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenItem)(schema.getTableGenItem().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenItem.CLASS_CODE == subClassCode ) {
				schema.getTableGenItem().deleteGenItem( Authorization, cur );
			}
			else if( IGiKbGenIterator.CLASS_CODE == subClassCode ) {
				schema.getTableGenIterator().deleteGenIterator( Authorization, (IGiKbGenIterator)cur );
			}
			else if( IGiKbGenReference.CLASS_CODE == subClassCode ) {
				schema.getTableGenReference().deleteGenReference( Authorization, (IGiKbGenReference)cur );
			}
			else if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, (IGiKbGenRule)cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else if( IGiKbGenBind.CLASS_CODE == subClassCode ) {
				schema.getTableGenBind().deleteGenBind( Authorization, (IGiKbGenBind)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGenItemByRuleTypeIdx( IGiKbAuthorization Authorization,
		short argRuleTypeId )
	{
		GiKbBuffGenItemByRuleTypeIdxKey key = (GiKbBuffGenItemByRuleTypeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByRuleTypeIdxKey();
		key.setRequiredRuleTypeId( argRuleTypeId );
		deleteGenItemByRuleTypeIdx( Authorization, key );
	}

	@Override
	public void deleteGenItemByRuleTypeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByRuleTypeIdxKey argKey )
	{
		final String S_ProcName = "deleteGenItemByRuleTypeIdx";
		GiKbBuffGenItem cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenItem> matchSet = new LinkedList<GiKbBuffGenItem>();
		Iterator<GiKbBuffGenItem> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenItem> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenItem)(schema.getTableGenItem().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenItem.CLASS_CODE == subClassCode ) {
				schema.getTableGenItem().deleteGenItem( Authorization, cur );
			}
			else if( IGiKbGenIterator.CLASS_CODE == subClassCode ) {
				schema.getTableGenIterator().deleteGenIterator( Authorization, (IGiKbGenIterator)cur );
			}
			else if( IGiKbGenReference.CLASS_CODE == subClassCode ) {
				schema.getTableGenReference().deleteGenReference( Authorization, (IGiKbGenReference)cur );
			}
			else if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, (IGiKbGenRule)cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else if( IGiKbGenBind.CLASS_CODE == subClassCode ) {
				schema.getTableGenBind().deleteGenBind( Authorization, (IGiKbGenBind)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGenItemByToolSetIdx( IGiKbAuthorization Authorization,
		short argToolSetId )
	{
		GiKbBuffGenItemByToolSetIdxKey key = (GiKbBuffGenItemByToolSetIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByToolSetIdxKey();
		key.setRequiredToolSetId( argToolSetId );
		deleteGenItemByToolSetIdx( Authorization, key );
	}

	@Override
	public void deleteGenItemByToolSetIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByToolSetIdxKey argKey )
	{
		final String S_ProcName = "deleteGenItemByToolSetIdx";
		GiKbBuffGenItem cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenItem> matchSet = new LinkedList<GiKbBuffGenItem>();
		Iterator<GiKbBuffGenItem> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenItem> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenItem)(schema.getTableGenItem().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenItem.CLASS_CODE == subClassCode ) {
				schema.getTableGenItem().deleteGenItem( Authorization, cur );
			}
			else if( IGiKbGenIterator.CLASS_CODE == subClassCode ) {
				schema.getTableGenIterator().deleteGenIterator( Authorization, (IGiKbGenIterator)cur );
			}
			else if( IGiKbGenReference.CLASS_CODE == subClassCode ) {
				schema.getTableGenReference().deleteGenReference( Authorization, (IGiKbGenReference)cur );
			}
			else if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, (IGiKbGenRule)cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else if( IGiKbGenBind.CLASS_CODE == subClassCode ) {
				schema.getTableGenBind().deleteGenBind( Authorization, (IGiKbGenBind)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGenItemByScopeIdx( IGiKbAuthorization Authorization,
		Short argScopeDefId )
	{
		GiKbBuffGenItemByScopeIdxKey key = (GiKbBuffGenItemByScopeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByScopeIdxKey();
		key.setOptionalScopeDefId( argScopeDefId );
		deleteGenItemByScopeIdx( Authorization, key );
	}

	@Override
	public void deleteGenItemByScopeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByScopeIdxKey argKey )
	{
		final String S_ProcName = "deleteGenItemByScopeIdx";
		GiKbBuffGenItem cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalScopeDefId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenItem> matchSet = new LinkedList<GiKbBuffGenItem>();
		Iterator<GiKbBuffGenItem> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenItem> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenItem)(schema.getTableGenItem().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenItem.CLASS_CODE == subClassCode ) {
				schema.getTableGenItem().deleteGenItem( Authorization, cur );
			}
			else if( IGiKbGenIterator.CLASS_CODE == subClassCode ) {
				schema.getTableGenIterator().deleteGenIterator( Authorization, (IGiKbGenIterator)cur );
			}
			else if( IGiKbGenReference.CLASS_CODE == subClassCode ) {
				schema.getTableGenReference().deleteGenReference( Authorization, (IGiKbGenReference)cur );
			}
			else if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, (IGiKbGenRule)cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else if( IGiKbGenBind.CLASS_CODE == subClassCode ) {
				schema.getTableGenBind().deleteGenBind( Authorization, (IGiKbGenBind)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGenItemByGenDefIdx( IGiKbAuthorization Authorization,
		short argGenDefId )
	{
		GiKbBuffGenItemByGenDefIdxKey key = (GiKbBuffGenItemByGenDefIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByGenDefIdxKey();
		key.setRequiredGenDefId( argGenDefId );
		deleteGenItemByGenDefIdx( Authorization, key );
	}

	@Override
	public void deleteGenItemByGenDefIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByGenDefIdxKey argKey )
	{
		final String S_ProcName = "deleteGenItemByGenDefIdx";
		GiKbBuffGenItem cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenItem> matchSet = new LinkedList<GiKbBuffGenItem>();
		Iterator<GiKbBuffGenItem> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenItem> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenItem)(schema.getTableGenItem().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenItem.CLASS_CODE == subClassCode ) {
				schema.getTableGenItem().deleteGenItem( Authorization, cur );
			}
			else if( IGiKbGenIterator.CLASS_CODE == subClassCode ) {
				schema.getTableGenIterator().deleteGenIterator( Authorization, (IGiKbGenIterator)cur );
			}
			else if( IGiKbGenReference.CLASS_CODE == subClassCode ) {
				schema.getTableGenReference().deleteGenReference( Authorization, (IGiKbGenReference)cur );
			}
			else if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, (IGiKbGenRule)cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else if( IGiKbGenBind.CLASS_CODE == subClassCode ) {
				schema.getTableGenBind().deleteGenBind( Authorization, (IGiKbGenBind)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGenItemByAltIdx( IGiKbAuthorization Authorization,
		String argName,
		short argToolSetId,
		Short argScopeDefId,
		short argGenDefId )
	{
		GiKbBuffGenItemByAltIdxKey key = (GiKbBuffGenItemByAltIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByAltIdxKey();
		key.setRequiredName( argName );
		key.setRequiredToolSetId( argToolSetId );
		key.setOptionalScopeDefId( argScopeDefId );
		key.setRequiredGenDefId( argGenDefId );
		deleteGenItemByAltIdx( Authorization, key );
	}

	@Override
	public void deleteGenItemByAltIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByAltIdxKey argKey )
	{
		final String S_ProcName = "deleteGenItemByAltIdx";
		GiKbBuffGenItem cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( argKey.getOptionalScopeDefId() != null ) {
			anyNotNull = true;
		}
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenItem> matchSet = new LinkedList<GiKbBuffGenItem>();
		Iterator<GiKbBuffGenItem> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenItem> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenItem)(schema.getTableGenItem().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenItem.CLASS_CODE == subClassCode ) {
				schema.getTableGenItem().deleteGenItem( Authorization, cur );
			}
			else if( IGiKbGenIterator.CLASS_CODE == subClassCode ) {
				schema.getTableGenIterator().deleteGenIterator( Authorization, (IGiKbGenIterator)cur );
			}
			else if( IGiKbGenReference.CLASS_CODE == subClassCode ) {
				schema.getTableGenReference().deleteGenReference( Authorization, (IGiKbGenReference)cur );
			}
			else if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, (IGiKbGenRule)cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else if( IGiKbGenBind.CLASS_CODE == subClassCode ) {
				schema.getTableGenBind().deleteGenBind( Authorization, (IGiKbGenBind)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGenItemByGelExecIdx( IGiKbAuthorization Authorization,
		Long argGelExecutableTenantId,
		Long argGelExecutableGelCacheId,
		Long argGelExecutableId )
	{
		GiKbBuffGenItemByGelExecIdxKey key = (GiKbBuffGenItemByGelExecIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByGelExecIdxKey();
		key.setOptionalGelExecutableTenantId( argGelExecutableTenantId );
		key.setOptionalGelExecutableGelCacheId( argGelExecutableGelCacheId );
		key.setOptionalGelExecutableId( argGelExecutableId );
		deleteGenItemByGelExecIdx( Authorization, key );
	}

	@Override
	public void deleteGenItemByGelExecIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByGelExecIdxKey argKey )
	{
		final String S_ProcName = "deleteGenItemByGelExecIdx";
		GiKbBuffGenItem cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalGelExecutableTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalGelExecutableGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalGelExecutableId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenItem> matchSet = new LinkedList<GiKbBuffGenItem>();
		Iterator<GiKbBuffGenItem> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenItem> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenItem)(schema.getTableGenItem().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenItem.CLASS_CODE == subClassCode ) {
				schema.getTableGenItem().deleteGenItem( Authorization, cur );
			}
			else if( IGiKbGenIterator.CLASS_CODE == subClassCode ) {
				schema.getTableGenIterator().deleteGenIterator( Authorization, (IGiKbGenIterator)cur );
			}
			else if( IGiKbGenReference.CLASS_CODE == subClassCode ) {
				schema.getTableGenReference().deleteGenReference( Authorization, (IGiKbGenReference)cur );
			}
			else if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, (IGiKbGenRule)cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else if( IGiKbGenBind.CLASS_CODE == subClassCode ) {
				schema.getTableGenBind().deleteGenBind( Authorization, (IGiKbGenBind)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}

	@Override
	public void deleteGenItemByProbeIdx( IGiKbAuthorization Authorization,
		Long argProbeTenantId,
		Long argProbeCartridgeId,
		Long argProbeGenItemId )
	{
		GiKbBuffGenItemByProbeIdxKey key = (GiKbBuffGenItemByProbeIdxKey)schema.getGiKbBuffFactory().getFactoryGenItem().newByProbeIdxKey();
		key.setOptionalProbeTenantId( argProbeTenantId );
		key.setOptionalProbeCartridgeId( argProbeCartridgeId );
		key.setOptionalProbeGenItemId( argProbeGenItemId );
		deleteGenItemByProbeIdx( Authorization, key );
	}

	@Override
	public void deleteGenItemByProbeIdx( IGiKbAuthorization Authorization,
		IGiKbGenItemByProbeIdxKey argKey )
	{
		final String S_ProcName = "deleteGenItemByProbeIdx";
		GiKbBuffGenItem cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalProbeTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalProbeCartridgeId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalProbeGenItemId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGenItem> matchSet = new LinkedList<GiKbBuffGenItem>();
		Iterator<GiKbBuffGenItem> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGenItem> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGenItem)(schema.getTableGenItem().readDerivedByItemIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredCartridgeId(),
				cur.getRequiredItemId() ));
			int subClassCode = cur.getClassCode();
			if( IGiKbGenItem.CLASS_CODE == subClassCode ) {
				schema.getTableGenItem().deleteGenItem( Authorization, cur );
			}
			else if( IGiKbGenIterator.CLASS_CODE == subClassCode ) {
				schema.getTableGenIterator().deleteGenIterator( Authorization, (IGiKbGenIterator)cur );
			}
			else if( IGiKbGenReference.CLASS_CODE == subClassCode ) {
				schema.getTableGenReference().deleteGenReference( Authorization, (IGiKbGenReference)cur );
			}
			else if( IGiKbGenRule.CLASS_CODE == subClassCode ) {
				schema.getTableGenRule().deleteGenRule( Authorization, (IGiKbGenRule)cur );
			}
			else if( IGiKbGenTrunc.CLASS_CODE == subClassCode ) {
				schema.getTableGenTrunc().deleteGenTrunc( Authorization, (IGiKbGenTrunc)cur );
			}
			else if( IGiKbGenFile.CLASS_CODE == subClassCode ) {
				schema.getTableGenFile().deleteGenFile( Authorization, (IGiKbGenFile)cur );
			}
			else if( IGiKbGenBind.CLASS_CODE == subClassCode ) {
				schema.getTableGenBind().deleteGenBind( Authorization, (IGiKbGenBind)cur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-by-suffix-class-walker-", (Integer)subClassCode, "Classcode not recognized: " + Integer.toString(subClassCode));
			}
		}
	}
}
