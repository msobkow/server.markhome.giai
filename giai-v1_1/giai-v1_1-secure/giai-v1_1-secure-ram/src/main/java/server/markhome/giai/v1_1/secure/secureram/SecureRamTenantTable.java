
// Description: Java 25 in-memory RAM DbIO implementation for Tenant.

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2021-2027 Robert Pomedli rpomedli@tournamenthouse.com
 *	
 *	Tournamenthouse International Movement Memory System (MMS) 1.1
 *	
 *	This file and related directories are part of The Tournamenthouse International
 *	Movement Memory System, Version 1.1.
 *	
 *	This file and related directories consist of proprietary software copyright
 *	and owned by Robert Pomedli of Tournamenthouse.com headquartered in Orleans,
 *	Ontario, Canada, and produced in accordance with Canadian Legal requirements.
 *	
 *	All rights reserved. You may not possess, review, reference, or use this
 *	file or the subdirectories below unless authorized in writing by Robert Pomedli.
 *	
 *	Unless required by applicable law or agreed to in writing, software
 *	distributed under the License is distributed on an "AS IS" BASIS,
 *	WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied,
 *	unless required by the Canadian Legal System or international Treaties that
 *	Canada has signed on to.
 *	
 *	See the License for the specific language governing permissions and
 *	limitations under the License.
 *	
 *	This project incorporates and requires the giai-core 1.1 services from Mark
 *	Stephen Sobkow's projects:
 *	
 *		git clone git://github.com/msobkow/server.markhome.giai.giai-core.git
 *	
 *	Tournamenthouse International and Robert Pomedli are granted a Commercial Distribution
 *	License for giai-core by Mark Stephen Sobkow effective 2026-12-01T00:00:00Z as described
 *	by the sample license included with this project source, allowing them to distribute
 *	modified versions of the giai-core source code if they so require.
 *	
 */

package server.markhome.giai.v1_1.secure.secureram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import com.tournamenthouse.mms.v1_1.movmemsys.movmemsys.*;
import server.markhome.giai.v1_1.secure.secure.buff.*;
import server.markhome.giai.v1_1.internet.internet.buff.*;
import com.tournamenthouse.mms.v1_1.movmemsys.movmemsys.buff.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import com.tournamenthouse.mms.v1_1.movmemsys.movmemsysobj.*;

/*
 *	SecureRamTenantTable in-memory RAM DbIO implementation
 *	for Tenant.
 */
public class SecureRamTenantTable
	implements ISecureTenantTable
{
	private ISecureSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				SecureBuffTenant > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				SecureBuffTenant >();
	private Map< SecureBuffTenantByClusterIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					SecureBuffTenant >> dictByClusterIdx
		= new HashMap< SecureBuffTenantByClusterIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					SecureBuffTenant >>();
	private Map< SecureBuffTenantByUNameIdxKey,
			SecureBuffTenant > dictByUNameIdx
		= new HashMap< SecureBuffTenantByUNameIdxKey,
			SecureBuffTenant >();

	public SecureRamTenantTable( ISecureSchema argSchema ) {
		schema = argSchema;
	}

	public SecureBuffTenant ensureRec(ISecureTenant rec) {
		return (((SecureBuffTenantFactoryService)(schema.getSecureBuffFactory().getFactoryTenant())).ensureRec(rec));
	}

	@Override
	public ISecureTenant createTenant( ISecureAuthorization Authorization,
		ISecureTenant iBuff )
	{
		final String S_ProcName = "createTenant";
		
		SecureBuffTenant Buff = (SecureBuffTenant)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextTenantIdGen();
		Buff.setRequiredId( pkey );
		SecureBuffTenantByClusterIdxKey keyClusterIdx = (SecureBuffTenantByClusterIdxKey)schema.getSecureBuffFactory().getFactoryTenant().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		SecureBuffTenantByUNameIdxKey keyUNameIdx = (SecureBuffTenantByUNameIdxKey)schema.getSecureBuffFactory().getFactoryTenant().newByUNameIdxKey();
		keyUNameIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keyUNameIdx.setRequiredTenantName( Buff.getRequiredTenantName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUNameIdx.containsKey( keyUNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"TenantUNameIdx",
				"TenantUNameIdx",
				keyUNameIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableCluster().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClusterId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"TenantCluster",
						"TenantCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, SecureBuffTenant > subdictClusterIdx;
		if( dictByClusterIdx.containsKey( keyClusterIdx ) ) {
			subdictClusterIdx = dictByClusterIdx.get( keyClusterIdx );
		}
		else {
			subdictClusterIdx = new HashMap< $implCommaIJavaOptAtomType$, SecureBuffTenant >();
			dictByClusterIdx.put( keyClusterIdx, subdictClusterIdx );
		}
		subdictClusterIdx.put( pkey, Buff );

		dictByUNameIdx.put( keyUNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == ISecureTenant.CLASS_CODE) {
				SecureBuffTenant retbuff = ((SecureBuffTenant)(schema.getSecureBuffFactory().getFactoryTenant().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public ISecureTenant readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamTenant.readDerived";
		ISecureTenant buff;
		if( PKey == null ) {
			return( null );
		}
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureTenant lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamTenant.lockDerived";
		ISecureTenant buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureTenant[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "SecureRamTenant.readAllDerived";
		ISecureTenant[] retList = new ISecureTenant[ dictByPKey.values().size() ];
		Iterator< SecureBuffTenant > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public ISecureTenant[] readDerivedByClusterIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 ClusterId )
	{
		final String S_ProcName = "SecureRamTenant.readDerivedByClusterIdx";
		SecureBuffTenantByClusterIdxKey key = (SecureBuffTenantByClusterIdxKey)schema.getSecureBuffFactory().getFactoryTenant().newByClusterIdxKey();

		key.setRequiredClusterId( ClusterId );
		ISecureTenant[] recArray;
		if( dictByClusterIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, SecureBuffTenant > subdictClusterIdx
				= dictByClusterIdx.get( key );
			recArray = new ISecureTenant[ subdictClusterIdx.size() ];
			Iterator< SecureBuffTenant > iter = subdictClusterIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, SecureBuffTenant > subdictClusterIdx
				= new HashMap< $implCommaIJavaOptAtomType$, SecureBuffTenant >();
			dictByClusterIdx.put( key, subdictClusterIdx );
			recArray = new ISecureTenant[0];
		}
		return( recArray );
	}

	@Override
	public ISecureTenant readDerivedByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 ClusterId,
		String TenantName )
	{
		final String S_ProcName = "SecureRamTenant.readDerivedByUNameIdx";
		SecureBuffTenantByUNameIdxKey key = (SecureBuffTenantByUNameIdxKey)schema.getSecureBuffFactory().getFactoryTenant().newByUNameIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredTenantName( TenantName );
		ISecureTenant buff;
		if( dictByUNameIdx.containsKey( key ) ) {
			buff = dictByUNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureTenant readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "SecureRamTenant.readDerivedByIdIdx() ";
		ISecureTenant buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureTenant readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamTenant.readRec";
		ISecureTenant buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != ISecureTenant.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureTenant lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		ISecureTenant buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != ISecureTenant.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureTenant[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "SecureRamTenant.readAllRec";
		ISecureTenant buff;
		ArrayList<ISecureTenant> filteredList = new ArrayList<ISecureTenant>();
		ISecureTenant[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureTenant.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new ISecureTenant[0] ) );
	}

	@Override
	public ISecureTenant readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "SecureRamTenant.readRecByIdIdx() ";
		ISecureTenant buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == ISecureTenant.CLASS_CODE ) ) {
			return( (ISecureTenant)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public ISecureTenant[] readRecByClusterIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 ClusterId )
	{
		final String S_ProcName = "SecureRamTenant.readRecByClusterIdx() ";
		ISecureTenant buff;
		ArrayList<ISecureTenant> filteredList = new ArrayList<ISecureTenant>();
		ISecureTenant[] buffList = readDerivedByClusterIdx( Authorization,
			ClusterId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureTenant.CLASS_CODE ) ) {
				filteredList.add( (ISecureTenant)buff );
			}
		}
		return( filteredList.toArray( new ISecureTenant[0] ) );
	}

	@Override
	public ISecureTenant readRecByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 ClusterId,
		String TenantName )
	{
		final String S_ProcName = "SecureRamTenant.readRecByUNameIdx() ";
		ISecureTenant buff = readDerivedByUNameIdx( Authorization,
			ClusterId,
			TenantName );
		if( ( buff != null ) && ( buff.getClassCode() == ISecureTenant.CLASS_CODE ) ) {
			return( (ISecureTenant)buff );
		}
		else {
			return( null );
		}
	}

	public ISecureTenant updateTenant( ISecureAuthorization Authorization,
		ISecureTenant iBuff )
	{
		SecureBuffTenant Buff = (SecureBuffTenant)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		SecureBuffTenant existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateTenant",
				"Existing record not found",
				"Existing record not found",
				"Tenant",
				"Tenant",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateTenant",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		SecureBuffTenantByClusterIdxKey existingKeyClusterIdx = (SecureBuffTenantByClusterIdxKey)schema.getSecureBuffFactory().getFactoryTenant().newByClusterIdxKey();
		existingKeyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		SecureBuffTenantByClusterIdxKey newKeyClusterIdx = (SecureBuffTenantByClusterIdxKey)schema.getSecureBuffFactory().getFactoryTenant().newByClusterIdxKey();
		newKeyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		SecureBuffTenantByUNameIdxKey existingKeyUNameIdx = (SecureBuffTenantByUNameIdxKey)schema.getSecureBuffFactory().getFactoryTenant().newByUNameIdxKey();
		existingKeyUNameIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeyUNameIdx.setRequiredTenantName( existing.getRequiredTenantName() );

		SecureBuffTenantByUNameIdxKey newKeyUNameIdx = (SecureBuffTenantByUNameIdxKey)schema.getSecureBuffFactory().getFactoryTenant().newByUNameIdxKey();
		newKeyUNameIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeyUNameIdx.setRequiredTenantName( Buff.getRequiredTenantName() );

		// Check unique indexes

		if( ! existingKeyUNameIdx.equals( newKeyUNameIdx ) ) {
			if( dictByUNameIdx.containsKey( newKeyUNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateTenant",
					"TenantUNameIdx",
					"TenantUNameIdx",
					newKeyUNameIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableCluster().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClusterId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateTenant",
						"Container",
						"Container",
						"TenantCluster",
						"TenantCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, SecureBuffTenant > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByClusterIdx.get( existingKeyClusterIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByClusterIdx.containsKey( newKeyClusterIdx ) ) {
			subdict = dictByClusterIdx.get( newKeyClusterIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, SecureBuffTenant >();
			dictByClusterIdx.put( newKeyClusterIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUNameIdx.remove( existingKeyUNameIdx );
		dictByUNameIdx.put( newKeyUNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteTenant( ISecureAuthorization Authorization,
		ISecureTenant iBuff )
	{
		final String S_ProcName = "SecureRamTenantTable.deleteTenant() ";
		SecureBuffTenant Buff = (SecureBuffTenant)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		SecureBuffTenant existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteTenant",
				pkey );
		}
					schema.getTableSecTentRole().deleteSecTentRoleByTenantIdx( Authorization,
						existing.getRequiredId() );
		SecureBuffSecTentGrp buffDelTentGrpMembs;
		ISecureSecTentGrp arrDelTentGrpMembs[] = schema.getTableSecTentGrp().readDerivedByTenantIdx( Authorization,
			existing.getRequiredId() );
		for( int idxDelTentGrpMembs = 0; idxDelTentGrpMembs < arrDelTentGrpMembs.length; idxDelTentGrpMembs++ ) {
			buffDelTentGrpMembs = (SecureBuffSecTentGrp)(arrDelTentGrpMembs[idxDelTentGrpMembs]);
					schema.getTableSecTentGrpMemb().deleteSecTentGrpMembByTentGrpIdx( Authorization,
						buffDelTentGrpMembs.getRequiredSecTentGrpId() );
		}
					schema.getTableSecTentGrp().deleteSecTentGrpByTenantIdx( Authorization,
						existing.getRequiredId() );
		SecureBuffTenantByClusterIdxKey keyClusterIdx = (SecureBuffTenantByClusterIdxKey)schema.getSecureBuffFactory().getFactoryTenant().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		SecureBuffTenantByUNameIdxKey keyUNameIdx = (SecureBuffTenantByUNameIdxKey)schema.getSecureBuffFactory().getFactoryTenant().newByUNameIdxKey();
		keyUNameIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyUNameIdx.setRequiredTenantName( existing.getRequiredTenantName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, SecureBuffTenant > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByClusterIdx.get( keyClusterIdx );
		subdict.remove( pkey );

		dictByUNameIdx.remove( keyUNameIdx );

	}
	@Override
	public void deleteTenantByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		SecureBuffTenant cur;
		LinkedList<SecureBuffTenant> matchSet = new LinkedList<SecureBuffTenant>();
		Iterator<SecureBuffTenant> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffTenant> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffTenant)(schema.getTableTenant().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTenant( Authorization, cur );
		}
	}

	@Override
	public void deleteTenantByClusterIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argClusterId )
	{
		SecureBuffTenantByClusterIdxKey key = (SecureBuffTenantByClusterIdxKey)schema.getSecureBuffFactory().getFactoryTenant().newByClusterIdxKey();
		key.setRequiredClusterId( argClusterId );
		deleteTenantByClusterIdx( Authorization, key );
	}

	@Override
	public void deleteTenantByClusterIdx( ISecureAuthorization Authorization,
		ISecureTenantByClusterIdxKey argKey )
	{
		SecureBuffTenant cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<SecureBuffTenant> matchSet = new LinkedList<SecureBuffTenant>();
		Iterator<SecureBuffTenant> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffTenant> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffTenant)(schema.getTableTenant().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTenant( Authorization, cur );
		}
	}

	@Override
	public void deleteTenantByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argClusterId,
		String argTenantName )
	{
		SecureBuffTenantByUNameIdxKey key = (SecureBuffTenantByUNameIdxKey)schema.getSecureBuffFactory().getFactoryTenant().newByUNameIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredTenantName( argTenantName );
		deleteTenantByUNameIdx( Authorization, key );
	}

	@Override
	public void deleteTenantByUNameIdx( ISecureAuthorization Authorization,
		ISecureTenantByUNameIdxKey argKey )
	{
		SecureBuffTenant cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<SecureBuffTenant> matchSet = new LinkedList<SecureBuffTenant>();
		Iterator<SecureBuffTenant> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffTenant> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffTenant)(schema.getTableTenant().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTenant( Authorization, cur );
		}
	}
}
