
// Description: Java 25 in-memory RAM DbIO implementation for Cluster.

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
 *	SecureRamClusterTable in-memory RAM DbIO implementation
 *	for Cluster.
 */
public class SecureRamClusterTable
	implements ISecureClusterTable
{
	private ISecureSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				SecureBuffCluster > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				SecureBuffCluster >();
	private Map< SecureBuffClusterByUDomNameIdxKey,
			SecureBuffCluster > dictByUDomNameIdx
		= new HashMap< SecureBuffClusterByUDomNameIdxKey,
			SecureBuffCluster >();
	private Map< SecureBuffClusterByUDescrIdxKey,
			SecureBuffCluster > dictByUDescrIdx
		= new HashMap< SecureBuffClusterByUDescrIdxKey,
			SecureBuffCluster >();

	public SecureRamClusterTable( ISecureSchema argSchema ) {
		schema = argSchema;
	}

	public SecureBuffCluster ensureRec(ISecureCluster rec) {
		return (((SecureBuffClusterFactoryService)(schema.getSecureBuffFactory().getFactoryCluster())).ensureRec(rec));
	}

	@Override
	public ISecureCluster createCluster( ISecureAuthorization Authorization,
		ISecureCluster iBuff )
	{
		final String S_ProcName = "createCluster";
		
		SecureBuffCluster Buff = (SecureBuffCluster)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextClusterIdGen();
		Buff.setRequiredId( pkey );
		SecureBuffClusterByUDomNameIdxKey keyUDomNameIdx = (SecureBuffClusterByUDomNameIdxKey)schema.getSecureBuffFactory().getFactoryCluster().newByUDomNameIdxKey();
		keyUDomNameIdx.setRequiredFullDomName( Buff.getRequiredFullDomName() );

		SecureBuffClusterByUDescrIdxKey keyUDescrIdx = (SecureBuffClusterByUDescrIdxKey)schema.getSecureBuffFactory().getFactoryCluster().newByUDescrIdxKey();
		keyUDescrIdx.setRequiredDescription( Buff.getRequiredDescription() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUDomNameIdx.containsKey( keyUDomNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"ClusterUDomNameIdx",
				"ClusterUDomNameIdx",
				keyUDomNameIdx );
		}

		if( dictByUDescrIdx.containsKey( keyUDescrIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"ClusterUDescrNameIdx",
				"ClusterUDescrNameIdx",
				keyUDescrIdx );
		}

		// Validate foreign keys

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		dictByUDomNameIdx.put( keyUDomNameIdx, Buff );

		dictByUDescrIdx.put( keyUDescrIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == ISecureCluster.CLASS_CODE) {
				SecureBuffCluster retbuff = ((SecureBuffCluster)(schema.getSecureBuffFactory().getFactoryCluster().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public ISecureCluster readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamCluster.readDerived";
		ISecureCluster buff;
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
	public ISecureCluster lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamCluster.lockDerived";
		ISecureCluster buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureCluster[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "SecureRamCluster.readAllDerived";
		ISecureCluster[] retList = new ISecureCluster[ dictByPKey.values().size() ];
		Iterator< SecureBuffCluster > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public ISecureCluster readDerivedByUDomNameIdx( ISecureAuthorization Authorization,
		String FullDomName )
	{
		final String S_ProcName = "SecureRamCluster.readDerivedByUDomNameIdx";
		SecureBuffClusterByUDomNameIdxKey key = (SecureBuffClusterByUDomNameIdxKey)schema.getSecureBuffFactory().getFactoryCluster().newByUDomNameIdxKey();

		key.setRequiredFullDomName( FullDomName );
		ISecureCluster buff;
		if( dictByUDomNameIdx.containsKey( key ) ) {
			buff = dictByUDomNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureCluster readDerivedByUDescrIdx( ISecureAuthorization Authorization,
		String Description )
	{
		final String S_ProcName = "SecureRamCluster.readDerivedByUDescrIdx";
		SecureBuffClusterByUDescrIdxKey key = (SecureBuffClusterByUDescrIdxKey)schema.getSecureBuffFactory().getFactoryCluster().newByUDescrIdxKey();

		key.setRequiredDescription( Description );
		ISecureCluster buff;
		if( dictByUDescrIdx.containsKey( key ) ) {
			buff = dictByUDescrIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureCluster readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "SecureRamCluster.readDerivedByIdIdx() ";
		ISecureCluster buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureCluster readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamCluster.readRec";
		ISecureCluster buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != ISecureCluster.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureCluster lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		ISecureCluster buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != ISecureCluster.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureCluster[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "SecureRamCluster.readAllRec";
		ISecureCluster buff;
		ArrayList<ISecureCluster> filteredList = new ArrayList<ISecureCluster>();
		ISecureCluster[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureCluster.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new ISecureCluster[0] ) );
	}

	@Override
	public ISecureCluster readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "SecureRamCluster.readRecByIdIdx() ";
		ISecureCluster buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == ISecureCluster.CLASS_CODE ) ) {
			return( (ISecureCluster)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public ISecureCluster readRecByUDomNameIdx( ISecureAuthorization Authorization,
		String FullDomName )
	{
		final String S_ProcName = "SecureRamCluster.readRecByUDomNameIdx() ";
		ISecureCluster buff = readDerivedByUDomNameIdx( Authorization,
			FullDomName );
		if( ( buff != null ) && ( buff.getClassCode() == ISecureCluster.CLASS_CODE ) ) {
			return( (ISecureCluster)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public ISecureCluster readRecByUDescrIdx( ISecureAuthorization Authorization,
		String Description )
	{
		final String S_ProcName = "SecureRamCluster.readRecByUDescrIdx() ";
		ISecureCluster buff = readDerivedByUDescrIdx( Authorization,
			Description );
		if( ( buff != null ) && ( buff.getClassCode() == ISecureCluster.CLASS_CODE ) ) {
			return( (ISecureCluster)buff );
		}
		else {
			return( null );
		}
	}

	public ISecureCluster updateCluster( ISecureAuthorization Authorization,
		ISecureCluster iBuff )
	{
		SecureBuffCluster Buff = (SecureBuffCluster)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		SecureBuffCluster existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateCluster",
				"Existing record not found",
				"Existing record not found",
				"Cluster",
				"Cluster",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateCluster",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		SecureBuffClusterByUDomNameIdxKey existingKeyUDomNameIdx = (SecureBuffClusterByUDomNameIdxKey)schema.getSecureBuffFactory().getFactoryCluster().newByUDomNameIdxKey();
		existingKeyUDomNameIdx.setRequiredFullDomName( existing.getRequiredFullDomName() );

		SecureBuffClusterByUDomNameIdxKey newKeyUDomNameIdx = (SecureBuffClusterByUDomNameIdxKey)schema.getSecureBuffFactory().getFactoryCluster().newByUDomNameIdxKey();
		newKeyUDomNameIdx.setRequiredFullDomName( Buff.getRequiredFullDomName() );

		SecureBuffClusterByUDescrIdxKey existingKeyUDescrIdx = (SecureBuffClusterByUDescrIdxKey)schema.getSecureBuffFactory().getFactoryCluster().newByUDescrIdxKey();
		existingKeyUDescrIdx.setRequiredDescription( existing.getRequiredDescription() );

		SecureBuffClusterByUDescrIdxKey newKeyUDescrIdx = (SecureBuffClusterByUDescrIdxKey)schema.getSecureBuffFactory().getFactoryCluster().newByUDescrIdxKey();
		newKeyUDescrIdx.setRequiredDescription( Buff.getRequiredDescription() );

		// Check unique indexes

		if( ! existingKeyUDomNameIdx.equals( newKeyUDomNameIdx ) ) {
			if( dictByUDomNameIdx.containsKey( newKeyUDomNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateCluster",
					"ClusterUDomNameIdx",
					"ClusterUDomNameIdx",
					newKeyUDomNameIdx );
			}
		}

		if( ! existingKeyUDescrIdx.equals( newKeyUDescrIdx ) ) {
			if( dictByUDescrIdx.containsKey( newKeyUDescrIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateCluster",
					"ClusterUDescrNameIdx",
					"ClusterUDescrNameIdx",
					newKeyUDescrIdx );
			}
		}

		// Validate foreign keys

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, SecureBuffCluster > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		dictByUDomNameIdx.remove( existingKeyUDomNameIdx );
		dictByUDomNameIdx.put( newKeyUDomNameIdx, Buff );

		dictByUDescrIdx.remove( existingKeyUDescrIdx );
		dictByUDescrIdx.put( newKeyUDescrIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteCluster( ISecureAuthorization Authorization,
		ISecureCluster iBuff )
	{
		final String S_ProcName = "SecureRamClusterTable.deleteCluster() ";
		SecureBuffCluster Buff = (SecureBuffCluster)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		SecureBuffCluster existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteCluster",
				pkey );
		}
					schema.getTableSecClusRole().deleteSecClusRoleByClusterIdx( Authorization,
						existing.getRequiredId() );
					schema.getTableSecClusGrp().deleteSecClusGrpByClusterIdx( Authorization,
						existing.getRequiredId() );
					schema.getTableTenant().deleteTenantByClusterIdx( Authorization,
						existing.getRequiredId() );
		SecureBuffClusterByUDomNameIdxKey keyUDomNameIdx = (SecureBuffClusterByUDomNameIdxKey)schema.getSecureBuffFactory().getFactoryCluster().newByUDomNameIdxKey();
		keyUDomNameIdx.setRequiredFullDomName( existing.getRequiredFullDomName() );

		SecureBuffClusterByUDescrIdxKey keyUDescrIdx = (SecureBuffClusterByUDescrIdxKey)schema.getSecureBuffFactory().getFactoryCluster().newByUDescrIdxKey();
		keyUDescrIdx.setRequiredDescription( existing.getRequiredDescription() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, SecureBuffCluster > subdict;

		dictByPKey.remove( pkey );

		dictByUDomNameIdx.remove( keyUDomNameIdx );

		dictByUDescrIdx.remove( keyUDescrIdx );

	}
	@Override
	public void deleteClusterByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		SecureBuffCluster cur;
		LinkedList<SecureBuffCluster> matchSet = new LinkedList<SecureBuffCluster>();
		Iterator<SecureBuffCluster> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffCluster> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffCluster)(schema.getTableCluster().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteCluster( Authorization, cur );
		}
	}

	@Override
	public void deleteClusterByUDomNameIdx( ISecureAuthorization Authorization,
		String argFullDomName )
	{
		SecureBuffClusterByUDomNameIdxKey key = (SecureBuffClusterByUDomNameIdxKey)schema.getSecureBuffFactory().getFactoryCluster().newByUDomNameIdxKey();
		key.setRequiredFullDomName( argFullDomName );
		deleteClusterByUDomNameIdx( Authorization, key );
	}

	@Override
	public void deleteClusterByUDomNameIdx( ISecureAuthorization Authorization,
		ISecureClusterByUDomNameIdxKey argKey )
	{
		SecureBuffCluster cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<SecureBuffCluster> matchSet = new LinkedList<SecureBuffCluster>();
		Iterator<SecureBuffCluster> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffCluster> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffCluster)(schema.getTableCluster().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteCluster( Authorization, cur );
		}
	}

	@Override
	public void deleteClusterByUDescrIdx( ISecureAuthorization Authorization,
		String argDescription )
	{
		SecureBuffClusterByUDescrIdxKey key = (SecureBuffClusterByUDescrIdxKey)schema.getSecureBuffFactory().getFactoryCluster().newByUDescrIdxKey();
		key.setRequiredDescription( argDescription );
		deleteClusterByUDescrIdx( Authorization, key );
	}

	@Override
	public void deleteClusterByUDescrIdx( ISecureAuthorization Authorization,
		ISecureClusterByUDescrIdxKey argKey )
	{
		SecureBuffCluster cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<SecureBuffCluster> matchSet = new LinkedList<SecureBuffCluster>();
		Iterator<SecureBuffCluster> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffCluster> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffCluster)(schema.getTableCluster().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteCluster( Authorization, cur );
		}
	}
}
